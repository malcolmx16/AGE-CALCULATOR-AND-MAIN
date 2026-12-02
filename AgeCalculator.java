import java.time.LocalDate;
import java.time.Period;

public class AgeCalculator {
    private LocalDate DateOfBirth;

    // Constructor to initialize the date of birth
    public AgeCalculator(LocalDate dateOfBirth) {
        this.DateOfBirth = dateOfBirth;
    }

    // Method to calculate the age
    public int calculateAge() {
        LocalDate currentDate = LocalDate.now();

        // Check if the birth date is valid (not in the future)
        if (DateOfBirth != null && DateOfBirth.isBefore(currentDate)) {
            return Period.between(DateOfBirth, currentDate).getYears();
        } else {
            return -1; // Indicates an invalid date
        }
    }
}
