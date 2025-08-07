import java.io.FileWriter;
import java.io.IOException;

public class SaveRegistrationToCSV {
    public void saveRegistrationToCSV(String newUsername, String password) {
        try (FileWriter registrationToCSVWriter = new FileWriter("users.csv", true)) {
            registrationToCSVWriter.append(newUsername).append(",").append(password).append("\n");
            System.out.println("Registration successful!");
        } catch (IOException e) {
            System.err.println("Error saving user data: " + e.getMessage());
        }
    }
}