package ru.urfu.student.project.app;

import ru.urfu.student.project.exception.InvalidDataException;
import ru.urfu.student.project.exception.MeasurementException;
import ru.urfu.student.project.model.*;
import ru.urfu.student.project.service.BodySurfaceService;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final BodySurfaceService service = new BodySurfaceService();

    public static void main(String[] args) throws InvalidDataException {
        System.out.println("=== Предметная область: Расчёт площади поверхности тела ===");
        System.out.println("ППТ по формуле Мостеллера: sqrt(вес * рост / 3600).\n");

        Person man1 = new ForMan("Алексей", 25, 85f, 185f, 40f);
        Person man2 = new ForMan("Дмитрий", 35, 90f, 178f, 45f);
        Person wom1 = new ForWoman("Мария", 20, 60f, 165f, 22f);
        Person wom2 = new ForWoman("Анна", 28, 65f, 170f, 25f);
        Person[] people = {man1, man2, wom1, wom2};

        menu();
        scanner.close();
    }

    private static void menu() {
        boolean running = true;
        while (running) {
            System.out.println("\nВыберите действие:\n" +
                    "1. Информация о разработчике.\n" +
                    "2. Рассчитать ППТ (с сохранением).\n" +
                    "3. История замеров (отсортированная).\n" +
                    "4. Фильтр по полу.\n" +
                    "5. Выход.");
            int choice = getInt();
            switch (choice) {
                case 1 -> System.out.println("Мария Башурова, РИ-250931");
                case 2 -> addRecord();
                case 3 -> showHistorySorted();
                case 4 -> showByGender();
                case 5 -> running = false;
                default -> System.out.println("Введены неправильные данные");
            }
        }
    }

    private static void addRecord() {
        System.out.println("Выберите пол:");
        for (Gender g : Gender.values()) {
            System.out.printf("  %d — %s%n", g.ordinal() + 1, g);
        }
        int choice = getInt();
        Gender gender;
        try {
            gender = Gender.values()[choice - 1];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Неверный выбор пола.");
            return;
        }

        System.out.print("Имя: ");
        String name = scanner.nextLine();
        System.out.print("Возраст: ");
        int age = getInt();
        System.out.print("Вес (кг): ");
        float weight = getFloat();
        System.out.print("Рост (см): ");
        float height = getFloat();

        try {
            Person p = switch (gender) {
                case MALE -> {
                    System.out.print("Мышечная масса (кг): ");
                    yield new ForMan(name, age, weight, height, getFloat());
                }
                case FEMALE -> {
                    System.out.print("Процент жира (%): ");
                    yield new ForWoman(name, age, weight, height, getFloat());
                }
            };
            Measurement m = service.createMeasurement(p);
            System.out.printf("ППТ: %.4f м²%n Замер сохранён.%n", m.bodySurface());

        } catch (InvalidDataException e) {          // checked — требование 3
            System.out.println("Ошибка данных: " + e.getMessage());
        } catch (MeasurementException e) {          // unchecked — требование 5
            System.out.println("Ошибка записи замера: " + e.getMessage());
        }
    }

    private static void showHistorySorted() {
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

    private static void showByGender() {
        if (service.isEmpty()) {
            System.out.println("История пуста.");
            return;
        }
        System.out.println("Фильтр по полу:");
        for (Gender g : Gender.values()) {
            System.out.printf("  %d — %s%n", g.ordinal() + 1, g);
        }
        int choice = getInt();
        Gender gender;
        try {
            gender = Gender.values()[choice - 1];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Неверный выбор.");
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

    private static int getInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Введите целое число: ");
            }
        }
    }

    private static float getFloat() {
        while (true) {
            try {
                float v = Float.parseFloat(scanner.nextLine().trim());
                if (v > 0) return v;
                System.out.print("Значение должно быть больше 0: ");
            } catch (NumberFormatException e) {
                System.out.print("Введите число: ");
            }
        }
    }
}