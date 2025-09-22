package org.example;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class JournalEntry {
    private final String lastName;
    private final String firstName;
    private final LocalDate birthDate;
    private final String phone;
    private final String address;

    public JournalEntry(String lastName, String firstName, LocalDate birthDate, String phone, String address) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.birthDate = birthDate;
        this.phone = phone;
        this.address = address;
    }

    @Override
    public String toString() {
        return "Student: " + lastName + " " + firstName +
                ", Birth date: " + birthDate.format(DateTimeFormatter.ofPattern("dd.MM.yyyy")) +
                ", Phone: " + phone +
                ", Address: " + address;
    }
}

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public static void main(String[] args) {
        List<JournalEntry> journal = new ArrayList<>();
        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Add entry");
            System.out.println("2. Show all entries");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    journal.add(createEntry());
                    break;
                case "2":
                    if (journal.isEmpty()) {
                        System.out.println("No entries yet.");
                    } else {
                        journal.forEach(System.out::println);
                    }
                    break;
                case "3":
                    System.out.println("Program finished.");
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static JournalEntry createEntry() {
        String lastName = inputName("Last name (letters only): ");
        String firstName = inputName("First name (letters only): ");
        LocalDate birthDate = inputDate("Birth date (dd.MM.yyyy): ");
        String phone = inputPhone("Phone (10 digits): ");
        String address = inputAddress("Address (street, building, apartment): ");

        return new JournalEntry(lastName, firstName, birthDate, phone, address);
    }

    private static String inputName(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            if (isAlphabetic(input)) {
                return input;
            } else {
                System.out.println("Error: use letters only.");
            }
        }
    }

    private static boolean isAlphabetic(String s) {
        if (s.isEmpty()) return false;
        for (char c : s.toCharArray()) {
            if (!Character.isLetter(c)) {
                return false;
            }
        }
        return true;
    }

    private static LocalDate inputDate(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            try {
                return LocalDate.parse(input, dateFormatter);
            } catch (DateTimeParseException e) {
                System.out.println("Error: use format dd.MM.yyyy.");
            }
        }
    }

    private static String inputPhone(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            if (isDigits(input) && input.length() == 10) {
                return input;
            } else {
                System.out.println("Error: phone must contain 10 digits.");
            }
        }
    }

    private static boolean isDigits(String s) {
        if (s.isEmpty()) return false;
        for (char c : s.toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }

    private static String inputAddress(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            } else {
                System.out.println("Error: address cannot be empty.");
            }
        }
    }
}
