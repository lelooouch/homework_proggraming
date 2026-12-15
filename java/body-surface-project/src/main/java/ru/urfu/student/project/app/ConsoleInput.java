package ru.urfu.student.project.app;

import java.io.InputStream;
import java.util.Scanner;

// читает строки из консоли
public class ConsoleInput {
    private final Scanner scanner;

    public ConsoleInput(InputStream inputStream) {
        this.scanner = new Scanner(inputStream);
    }

    public String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}
