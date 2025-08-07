import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class CheckLoginCredentials {
    public boolean checkLoginCredentials(String username, String password) {
        try {
            if (!Files.exists(Paths.get("users.csv"))) {
                return false;
            }
            List<String> userCredentialsList = Files.readAllLines(Paths.get("users.csv"));
            for (String lineOfUserCredentialsList : userCredentialsList) {
                String[] splittedLineOfUserCredentialsList = lineOfUserCredentialsList.split(",");
                if (splittedLineOfUserCredentialsList.length >= 2 &&
                        splittedLineOfUserCredentialsList[0].trim().equals(username.trim()) &&
                        splittedLineOfUserCredentialsList[1].trim().equals(password.trim())) {
                    return true;
                }
            }
        }
        catch (IOException e) {
            System.err.println("Error reading user data: " + e.getMessage());
        }
        return false;
    }
}