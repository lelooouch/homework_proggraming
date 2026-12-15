package ru.urfu.student.project.service;

import ru.urfu.student.project.exception.MeasurementException;
import ru.urfu.student.project.model.Gender;
import ru.urfu.student.project.model.Measurement;
import ru.urfu.student.project.model.Person;
import ru.urfu.student.project.storage.MeasurementCsvRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class BodySurfaceService {
    private final List<Measurement> history = new ArrayList<>();
    private final MeasurementCsvRepository repository;

    public BodySurfaceService(MeasurementCsvRepository repository) {
        this.repository = Objects.requireNonNull(repository, "Репозиторий не может быть null");
        history.addAll(repository.load());
    }

    public Measurement createMeasurement(Person person) {
        if (person == null) {
            throw new MeasurementException("Нельзя создать замер без данных человека");
        }

        Measurement measurement = new Measurement(
                person.getName(),
                person.getGender(),
                person.getWeight(),
                person.getHeight(),
                person.calculateBodySurface());
        List<Measurement> updatedHistory = new ArrayList<>(history);
        updatedHistory.add(measurement);
        repository.save(updatedHistory);
        history.add(measurement);
        return measurement;
    }

    public List<Measurement> getHistorySorted() {
        List<Measurement> sorted = new ArrayList<>(history);
        Collections.sort(sorted);
        return sorted;
    }

    public List<Measurement> filterByGender(Gender gender) {
        if (gender == null) {
            throw new MeasurementException("Для фильтрации нужно выбрать пол");
        }
        return history.stream()
                .filter(measurement -> measurement.gender() == gender)
                .collect(Collectors.toList());
    }

    public boolean isEmpty() {
        return history.isEmpty();
    }

    public int getHistorySize() {
        return history.size();
    }
}
