import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class IsUsernameAvailable {

     public boolean isUsernameAvailable(String username) {
        try {
            if (!Files.exists(Paths.get("users.csv"))) {
                return true;
            }
            List<String> userCredentialsList = Files.readAllLines(Paths.get("users.csv"));
            return userCredentialsList.stream()
                    .map(lineOfUserCredentialsList -> lineOfUserCredentialsList.split(",")[0])
                    .noneMatch(existingUsername -> existingUsername.equals(username));
        }
        catch (IOException e) {
            System.err.println("Error checking username: " + e.getMessage());
            return false;
        }
    }
}