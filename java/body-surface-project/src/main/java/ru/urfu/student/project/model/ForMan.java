package ru.urfu.student.project.model;

import ru.urfu.student.project.exception.InvalidDataException;

import java.util.Objects;

public class ForMan extends Person {
    private float muscleMass;

    public ForMan(String name, int age, float weight, float height, float muscleMass)
            throws InvalidDataException {
        super(name, age, weight, height, Gender.MALE);
        validateMuscleMass(muscleMass, weight);
        this.muscleMass = muscleMass;
    }

    public float getMuscleMass() {
        return muscleMass;
    }

    public void setMuscleMass(float muscleMass) throws InvalidDataException {
        validateMuscleMass(muscleMass, getWeight());
        this.muscleMass = muscleMass;
    }

    @Override
    public void setWeight(float weight) throws InvalidDataException {
        if (muscleMass > weight) {
            throw new InvalidDataException("Вес не может быть меньше мышечной массы");
        }
        super.setWeight(weight);
    }

    private static void validateMuscleMass(float muscleMass, float weight)
            throws InvalidDataException {
        if (!Float.isFinite(muscleMass) || muscleMass <= 0) {
            throw new InvalidDataException("Мышечная масса должна быть конечным числом больше 0");
        }
        if (muscleMass > weight) {
            throw new InvalidDataException("Мышечная масса не может превышать общий вес");
        }
    }

    @Override
    public double calculateBodySurface() {
        double base = Math.sqrt((double) getWeight() * getHeight() / 3600);
        return base * (1 + (muscleMass / getWeight()) * 0.05);
    }

    @Override
    public String toString() {
        return "ForMan{" + super.toString() + ", muscleMass=" + muscleMass + '}';
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!super.equals(other)) {
            return false;
        }
        ForMan forMan = (ForMan) other;
        return Float.compare(muscleMass, forMan.muscleMass) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), muscleMass);
    }
}
