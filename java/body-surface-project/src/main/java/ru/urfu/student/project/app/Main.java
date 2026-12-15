package ru.urfu.student.project.app;

import ru.urfu.student.project.exception.InvalidDataException;
import ru.urfu.student.project.exception.MeasurementException;
import ru.urfu.student.project.model.ForMan;
import ru.urfu.student.project.model.ForWoman;
import ru.urfu.student.project.model.Gender;
import ru.urfu.student.project.model.Measurement;
import ru.urfu.student.project.model.Person;
import ru.urfu.student.project.service.BodySurfaceService;
import ru.urfu.student.project.storage.MeasurementCsvRepository;

import java.nio.file.Path;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {
    private static final ConsoleInput INPUT = new ConsoleInput(System.in);
    private static final int MAX_AGE = 120;
    private static final float MAX_WEIGHT_KG = 500.0f;
    private static final float MAX_HEIGHT_CM = 300.0f;

    public static void main(String[] args) {
        Path csvPath = args.length > 0 && !args[0].isBlank()
                ? Path.of(args[0])
                : Path.of("measurements.csv");
        BodySurfaceService service = new BodySurfaceService(
                new MeasurementCsvRepository(csvPath));

        System.out.println("=== Расчёт площади поверхности тела ===");
        System.out.println("ППТ по формуле Мостеллера: sqrt(вес * рост / 3600).\n");
        if (!service.isEmpty()) {
            System.out.println("Загружено замеров из файла: " + service.getHistorySize());
        }
        menu(service);
    }

    private static void menu(BodySurfaceService service) {
        boolean running = true;
        while (running) {
            System.out.println("\nВыберите действие:\n"
                    + "1. Информация о разработчике.\n"
                    + "2. Рассчитать ППТ (с сохранением).\n"
                    + "3. История замеров (отсортированная).\n"
                    + "4. Фильтр по полу.\n"
                    + "5. Выход.");
            int choice = readValue("Ваш выбор: ", Integer::parseInt,
                    value -> true, "Введите целое число.");
            switch (choice) {
                case 1 -> System.out.println("Мария Башурова, РИ-250931");
                case 2 -> addRecord(service);
                case 3 -> showHistorySorted(service);
                case 4 -> showByGender(service);
                case 5 -> running = false;
                default -> System.out.println("Выберите пункт меню от 1 до 5.");
            }
        }
    }

    private static void addRecord(BodySurfaceService service) {
        Gender gender = selectGender("Выберите пол:");
        if (gender == null) {
            return;
        }

        String name = readValue("Имя: ", Function.identity(),
                value -> !value.isBlank(), "Имя не может быть пустым.");
        int age = readValue("Возраст (1–" + MAX_AGE + "): ", Integer::parseInt,
                value -> value > 0 && value <= MAX_AGE,
                "Возраст должен быть целым числом от 1 до " + MAX_AGE + ".");
        float weight = readPositiveFloat("Вес (кг): ", MAX_WEIGHT_KG);
        float height = readPositiveFloat("Рост (см): ", MAX_HEIGHT_CM);

        try {
            Person person = createPerson(gender, name, age, weight, height);
            Measurement measurement = service.createMeasurement(person);
            System.out.printf("ППТ: %.4f м²%nЗамер сохранён.%n", measurement.bodySurface());
        } catch (InvalidDataException e) {
            System.out.println("Ошибка данных: " + e.getMessage());
        } catch (MeasurementException e) {
            System.out.println("Ошибка записи замера: " + e.getMessage());
        }
    }

    private static Person createPerson(Gender gender, String name, int age,
                                       float weight, float height)
            throws InvalidDataException {
        return switch (gender) {
            case MALE -> {
                float muscleMass = readValue("Мышечная масса (кг): ", Float::parseFloat,
                        value -> Float.isFinite(value) && value > 0 && value <= weight,
                        "Мышечная масса должна быть больше 0 и не превышать вес.");
                yield new ForMan(name, age, weight, height, muscleMass);
            }
            case FEMALE -> {
                float bodyFatPercentage = readValue("Процент жира (0–100): ", Float::parseFloat,
                        value -> Float.isFinite(value) && value >= 0 && value <= 100,
                        "Процент жира должен быть числом от 0 до 100.");
                yield new ForWoman(name, age, weight, height, bodyFatPercentage);
            }
        };
    }

    private static float readPositiveFloat(String prompt, float maximum) {
        return readValue(prompt, Float::parseFloat,
                value -> Float.isFinite(value) && value > 0 && value <= maximum,
                "Введите конечное число больше 0 и не больше " + maximum + ".");
    }

    private static Gender selectGender(String prompt) {
        System.out.println(prompt);
        for (Gender gender : Gender.values()) {
            System.out.printf("  %d — %s%n", gender.ordinal() + 1, gender.getDisplayName());
        }

        int choice = readValue("Выбор: ", Integer::parseInt,
                value -> true, "Введите номер пола целым числом.");
        try {
            return Gender.values()[choice - 1];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Неверный выбор пола. Допустимые значения: 1 или 2.");
            return null;
        }
    }

    private static void showHistorySorted(BodySurfaceService service) {
        if (service.isEmpty()) {
            System.out.println("История пуста.");
            return;
        }
        System.out.println("\n=== Замеры по ППТ (возрастание) ===");
        List<Measurement> sorted = service.getHistorySorted();
        for (int i = 0; i < sorted.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, sorted.get(i));
        }
    }

    private static void showByGender(BodySurfaceService service) {
        if (service.isEmpty()) {
            System.out.println("История пуста.");
            return;
        }
        Gender gender = selectGender("Фильтр по полу:");
        if (gender == null) {
            return;
        }

        List<Measurement> filtered = service.filterByGender(gender);
        System.out.printf("\n=== Замеры: %s ===%n", gender.getDisplayName());
        if (filtered.isEmpty()) {
            System.out.println("Замеров не найдено.");
        } else {
            filtered.forEach(System.out::println);
        }
    }

    private static <T> T readValue(String prompt, Function<String, T> parser,
                                   Predicate<T> validator, String errorMessage) {
        while (true) {
            T value;
            try {
                value = parser.apply(INPUT.readLine(prompt));
            } catch (NumberFormatException e) {
                System.out.println(errorMessage);
                continue;
            }

            if (validator.test(value)) {
                return value;
            }
            System.out.println(errorMessage);
        }
    }
}
