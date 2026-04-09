package app;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class HelloApp {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter your name: ");
            String name = scanner.nextLine();
            System.out.println("Hello, " + name + "!");
        } catch (NoSuchElementException e) {
            System.out.println("Hello, stranger!");
        }
    }
}