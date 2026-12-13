package ru.urfu.student.project.model;

import ru.urfu.student.project.exception.InvalidDataException;
import java.util.Objects;

public class ForWoman extends Person {
    private float bodyFatPercentage;

    public ForWoman(String name, int age, float weight, float height, float bodyFatPercentage) throws InvalidDataException{
        super(name, age, weight, height, Gender.FEMALE);
        if (bodyFatPercentage < 0 || bodyFatPercentage > 100) {
            throw new InvalidDataException("Процент жира должен быть от 0 до 100");
        }
        this.bodyFatPercentage = bodyFatPercentage;
    }

    public float getBodyFatPercentage() { return bodyFatPercentage; }

    public void setBodyFatPercentage(float bodyFatPercentage) throws InvalidDataException{
        if (bodyFatPercentage < 0 || bodyFatPercentage > 100) {
            throw new InvalidDataException("Процент жира должен быть от 0 до 100");
        }
        this.bodyFatPercentage = bodyFatPercentage;
    }

    // базовая формула с поправкой на процент жира
    @Override
    public double calculateBodySurface() {
        double base = Math.sqrt(weight * height / 3600);
        return base * (1 - (bodyFatPercentage / 100) * 0.02);
    }

    @Override
    public String toString() {
        return "ForWoman{" + super.toString() + ", bodyFatPercentage=" + bodyFatPercentage + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!super.equals(o)) return false;
        ForWoman forWoman = (ForWoman) o;
        return Float.compare(forWoman.bodyFatPercentage, bodyFatPercentage) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), bodyFatPercentage);
    }
}