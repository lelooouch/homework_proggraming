package ru.urfu.student.project.model;

import ru.urfu.student.project.exception.InvalidDataException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;


public abstract class Person implements Comparable<Person> {
    private String name;
    private int age;
    protected float weight;
    protected float height;
    private Gender gender;

    Scanner scanner = new Scanner(System.in);

    public Person(String name, int age, float weight, float height, Gender gender) throws InvalidDataException {
        if (name == null) {
            throw new InvalidDataException("Имя не может быть пустым");
        }
        if (age <= 0 || age > 120) {
            throw new InvalidDataException("Возраст должен быть от 1 до 120");
        }
        if (weight <= 0) {
            throw new InvalidDataException("Вес должен быть положительным");
        }
        if (height <= 0) {
            throw new InvalidDataException("Рост должен быть положительным");
        }
        if (gender == null) {
            throw new InvalidDataException("Пол не может быть null");
        }

        this.name = name;
        this.age = age;
        this.weight = weight;
        this.height = height;
        this.gender = gender;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public float getWeight() { return weight; }
    public float getHeight() { return height; }
    public Gender getGender() { return gender; }

    public void setName(String name) throws InvalidDataException{
        if (name == null) {
            throw new InvalidDataException("Имя не может быть пустым");
        }
        this.name = name;
    }

    public void setAge(int age) throws InvalidDataException {
        if (age <= 0 || age > 150) {
            throw new InvalidDataException("Возраст должен быть от 1 до 150");
        }
        this.age = age;
    }

    public void setWeight(float weight) throws InvalidDataException{
        if (weight <= 0) {
            throw new InvalidDataException("Вес должен быть положительным");
        }
        this.weight = weight;
    }

    public void setHeight(float height) throws InvalidDataException{
        if (height <= 0) {
            throw new InvalidDataException("Рост должен быть положительным");
        }
        this.height = height;
    }

    public abstract double calculateBodySurface();

    @Override
    public int compareTo(Person other) {
        return this.name.compareTo(other.name);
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
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person person)) return false;
        return age == person.age &&
                Float.compare(person.weight, weight) == 0 &&
                Float.compare(person.height, height) == 0 &&
                gender == person.gender &&
                Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, weight, height);
    }

}