package ru.urfu.student.project.model;

import ru.urfu.student.project.exception.InvalidDataException;

import java.util.Objects;

public class ForWoman extends Person {
    private float bodyFatPercentage;

    public ForWoman(String name, int age, float weight, float height,
                    float bodyFatPercentage) throws InvalidDataException {
        super(name, age, weight, height, Gender.FEMALE);
        validateBodyFatPercentage(bodyFatPercentage);
        this.bodyFatPercentage = bodyFatPercentage;
    }

    public float getBodyFatPercentage() {
        return bodyFatPercentage;
    }

    public void setBodyFatPercentage(float bodyFatPercentage) throws InvalidDataException {
        validateBodyFatPercentage(bodyFatPercentage);
        this.bodyFatPercentage = bodyFatPercentage;
    }

    private static void validateBodyFatPercentage(float bodyFatPercentage)
            throws InvalidDataException {
        if (!Float.isFinite(bodyFatPercentage)
                || bodyFatPercentage < 0
                || bodyFatPercentage > 100) {
            throw new InvalidDataException("Процент жира должен быть конечным числом от 0 до 100");
        }
    }

    @Override
    public double calculateBodySurface() {
        double base = Math.sqrt((double) getWeight() * getHeight() / 3600);
        return base * (1 - (bodyFatPercentage / 100) * 0.02);
    }

    @Override
    public String toString() {
        return "ForWoman{" + super.toString()
                + ", bodyFatPercentage=" + bodyFatPercentage + '}';
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!super.equals(other)) {
            return false;
        }
        ForWoman forWoman = (ForWoman) other;
        return Float.compare(bodyFatPercentage, forWoman.bodyFatPercentage) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), bodyFatPercentage);
    }
}
