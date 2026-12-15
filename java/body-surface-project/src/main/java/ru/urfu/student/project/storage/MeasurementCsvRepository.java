package ru.urfu.student.project.storage;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;
import ru.urfu.student.project.exception.MeasurementException;
import ru.urfu.student.project.model.Gender;
import ru.urfu.student.project.model.Measurement;

import java.io.IOException;
import java.io.Reader;
import java.io.UncheckedIOException;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class MeasurementCsvRepository {
    private static final String[] HEADERS =
            {"personName", "gender", "weight", "height", "bodySurface", "timestamp"};
    private static final DateTimeFormatter TIMESTAMP_FORMAT =
            DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

    private final Path file;

    public MeasurementCsvRepository(String fileName) {
        this(Path.of(fileName));
    }

    public MeasurementCsvRepository(Path file) {
        this.file = file;
    }

    public List<Measurement> load() {
        List<Measurement> result = new ArrayList<>();
        if (!Files.exists(file)) {
            return result;
        }

        try (Reader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8);
             CSVParser parser = new CSVParser(reader,
                     CSVFormat.DEFAULT.builder()
                             .setHeader(HEADERS)
                             .setSkipHeaderRecord(true)
                             .build())) {
            for (CSVRecord record : parser) {
                try {
                    result.add(parseRecord(record));
                } catch (RuntimeException e) {
                    System.err.printf("Пропущена повреждённая строка CSV %d: %s%n",
                            record.getRecordNumber(), e.getMessage());
                }
            }
        } catch (IOException | UncheckedIOException e) {
            System.err.println("Не удалось прочитать файл замеров: " + e.getMessage());
        }
        return result;
    }

    public void save(List<Measurement> measurements) {
        try {
            Path parent = file.toAbsolutePath().getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            try (Writer writer = Files.newBufferedWriter(file, StandardCharsets.UTF_8);
                 CSVPrinter printer = new CSVPrinter(writer,
                         CSVFormat.DEFAULT.builder().setHeader(HEADERS).build())) {
                for (Measurement measurement : measurements) {
                    printer.printRecord(
                            measurement.personName(),
                            measurement.gender().name(),
                            measurement.weight(),
                            measurement.height(),
                            measurement.bodySurface(),
                            measurement.timestamp().format(TIMESTAMP_FORMAT));
                }
            }
        } catch (IOException e) {
            throw new MeasurementException(
                    "Не удалось сохранить историю замеров в файл: " + e.getMessage());
        }
    }

    private Measurement parseRecord(CSVRecord record) {
        if (!record.isConsistent()) {
            throw new MeasurementException("В CSV строке неверное количество полей");
        }
        return new Measurement(
                record.get("personName"),
                Gender.valueOf(record.get("gender")),
                Float.parseFloat(record.get("weight")),
                Float.parseFloat(record.get("height")),
                Double.parseDouble(record.get("bodySurface")),
                LocalDateTime.parse(record.get("timestamp"), TIMESTAMP_FORMAT));
    }
}
