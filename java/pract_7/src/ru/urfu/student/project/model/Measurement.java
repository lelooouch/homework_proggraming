package ru.urfu.student.project.model;

import ru.urfu.student.project.exception.MeasurementException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public record Measurement(
        String personName,
        Gender gender,
        float weight,
        float height,
        double bodySurface,
        LocalDateTime timestamp
) implements Comparable<Measurement> {

    public Measurement {
        if (personName == null || personName.isBlank()) {
            throw new MeasurementException("Имя не может быть пустым");
        }
        if (weight <= 0) {
            throw new MeasurementException("Вес должен быть положительным, получено: " + weight);
        }
        if (height <= 0) {
            throw new MeasurementException("Рост должен быть положительным, получено: " + height);
        }
        if (bodySurface <= 0) {
            throw new MeasurementException("ППТ должна быть положительной, получено: " + bodySurface);
        }
        if (timestamp == null) {
            throw new MeasurementException("Время замера не может быть null");
        }
    }

    public Measurement(String personName, Gender gender, float weight, float height, double bodySurface) {
        this(personName, gender, weight, height, bodySurface, LocalDateTime.now());
    }

    @Override
    public int compareTo(Measurement other) {
        return Double.compare(this.bodySurface, other.bodySurface);
    }

    @Override
    public String toString() {
        String time = timestamp.format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"));
        return String.format("[%s] %s (%s): вес=%.1f кг, рост=%.1f см, ППТ=%.4f м²",
                time, personName, gender.getDisplayName(), weight, height, bodySurface);
    }
}