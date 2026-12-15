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
    private static final DateTimeFormatter DISPLAY_FORMAT =
            DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    public Measurement {
        if (personName == null || personName.isBlank()) {
            throw new MeasurementException("Имя не может быть пустым");
        }
        personName = personName.trim();
        if (gender == null) {
            throw new MeasurementException("Пол замера не может быть null");
        }
        if (!Float.isFinite(weight) || weight <= 0) {
            throw new MeasurementException("Вес должен быть конечным числом больше 0");
        }
        if (!Float.isFinite(height) || height <= 0) {
            throw new MeasurementException("Рост должен быть конечным числом больше 0");
        }
        if (!Double.isFinite(bodySurface) || bodySurface <= 0) {
            throw new MeasurementException("ППТ должна быть конечным числом больше 0");
        }
        if (timestamp == null) {
            throw new MeasurementException("Время замера не может быть null");
        }
    }

    public Measurement(String personName, Gender gender, float weight, float height,
                       double bodySurface) {
        this(personName, gender, weight, height, bodySurface, LocalDateTime.now());
    }

    @Override
    public int compareTo(Measurement other) {
        return Double.compare(bodySurface, other.bodySurface);
    }

    @Override
    public String toString() {
        String time = timestamp.format(DISPLAY_FORMAT);
        return String.format("[%s] %s (%s): вес=%.1f кг, рост=%.1f см, ППТ=%.4f м²",
                time, personName, gender.getDisplayName(), weight, height, bodySurface);
    }
}
