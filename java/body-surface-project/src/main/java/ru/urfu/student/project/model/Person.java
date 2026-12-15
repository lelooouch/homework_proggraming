package ru.urfu.student.project.model;

import ru.urfu.student.project.exception.InvalidDataException;

import java.util.Objects;

public abstract class Person implements Comparable<Person> {
    private static final float MAX_WEIGHT_KG = 500.0f;
    private static final float MAX_HEIGHT_CM = 300.0f;

    private String name;
    private int age;
    private float weight;
    private float height;
    private final Gender gender;

    protected Person(String name, int age, float weight, float height, Gender gender)
            throws InvalidDataException {
        validateName(name);
        validateAge(age);
        validateBodyMeasurement(weight, "Вес", MAX_WEIGHT_KG);
        validateBodyMeasurement(height, "Рост", MAX_HEIGHT_CM);
        if (gender == null) {
            throw new InvalidDataException("Пол не может быть null");
        }

        this.name = name.trim();
        this.age = age;
        this.weight = weight;
        this.height = height;
        this.gender = gender;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public float getWeight() {
        return weight;
    }

    public float getHeight() {
        return height;
    }

    public Gender getGender() {
        return gender;
    }

    public void setName(String name) throws InvalidDataException {
        validateName(name);
        this.name = name.trim();
    }

    public void setAge(int age) throws InvalidDataException {
        validateAge(age);
        this.age = age;
    }

    public void setWeight(float weight) throws InvalidDataException {
        validateBodyMeasurement(weight, "Вес", MAX_WEIGHT_KG);
        this.weight = weight;
    }

    public void setHeight(float height) throws InvalidDataException {
        validateBodyMeasurement(height, "Рост", MAX_HEIGHT_CM);
        this.height = height;
    }

    private static void validateName(String name) throws InvalidDataException {
        if (name == null || name.isBlank()) {
            throw new InvalidDataException("Имя не может быть пустым");
        }
    }

    private static void validateAge(int age) throws InvalidDataException {
        if (age <= 0 || age > 120) {
            throw new InvalidDataException("Возраст должен быть от 1 до 120");
        }
    }

    private static void validateBodyMeasurement(float value, String fieldName, float maximum)
            throws InvalidDataException {
        if (!Float.isFinite(value) || value <= 0 || value > maximum) {
            throw new InvalidDataException(fieldName + " должно быть больше 0 и не превышать "
                    + maximum);
        }
    }

    public abstract double calculateBodySurface();

    @Override
    public int compareTo(Person other) {
        return name.compareTo(other.name);
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", gender=" + gender +
                ", weight=" + weight +
                ", height=" + height +
                '}';
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Person person = (Person) other;
        return age == person.age
                && Float.compare(weight, person.weight) == 0
                && Float.compare(height, person.height) == 0
                && gender == person.gender
                && Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, weight, height, gender);
    }
}
