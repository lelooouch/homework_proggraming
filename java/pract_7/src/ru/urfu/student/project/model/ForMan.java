package ru.urfu.student.project.model;

import ru.urfu.student.project.exception.InvalidDataException;
import java.util.Objects;

public class ForMan extends Person {
    private float muscleMass;

    public ForMan(String name, int age, float weight, float height, float muscleMass) throws InvalidDataException{
        super(name, age, weight, height, Gender.MALE);
        if (muscleMass <= 0) {
            throw new InvalidDataException("Мышечная масса должна быть положительной");
        }
        if (muscleMass > weight) {
            throw new InvalidDataException("Мышечная масса не может превышать общий вес");
        }
        this.muscleMass = muscleMass;
    }

    public float getMuscleMass() { return muscleMass; }

    public void setMuscleMass(float muscleMass) throws InvalidDataException{
        if (muscleMass <= 0 || muscleMass > getWeight()) {
            throw new InvalidDataException("Некорректная мышечная масса");
        }
        this.muscleMass = muscleMass;
    }

    //базовая формула + коэффициент мышечной массы
    @Override
    public double calculateBodySurface() {
        double base = Math.sqrt(weight * height / 3600);
        return base * (1 + (muscleMass / getWeight()) * 0.05);
    }

    @Override
    public String toString() {
        return "ForMan{" + super.toString() + ", muscleMass=" + muscleMass + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!super.equals(o)) return false;
        ForMan forMan = (ForMan) o;
        return Float.compare(forMan.muscleMass, muscleMass) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), muscleMass);
    }
}