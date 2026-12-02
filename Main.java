import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        System.out.println("=== Age Calculator Application ===");
        System.out.print("Enter your date of birth (Format: yyyy-MM-dd): ");
        String inputDate = scanner.nextLine();

        try {
            // Parse the string input into a LocalDate object
            LocalDate dob = LocalDate.parse(inputDate, formatter);

            // INSTANTIATION: Creating an instance of the AgeCalculator class
            AgeCalculator calculator = new AgeCalculator(dob);

            // Call the method on the instantiated object
            int age = calculator.calculateAge();

            if (age >= 0) {
                System.out.println("Success! You are " + age + " years old.");
            } else {
                System.out.println("Error: The date of birth cannot be in the future.");
            }

        } catch (DateTimeParseException e) {
            System.out.println("Invalid format! Please enter the date strictly in YYYY-MM-DD format.");
        } finally {
            scanner.close();
        }
    }
}
