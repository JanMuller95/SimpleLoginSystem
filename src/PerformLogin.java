import java.util.Scanner;

public class PerformLogin {

    private final Scanner scanner;
    private final CheckLoginCredentials checkLoginCredentials;

    public PerformLogin(Scanner scanner,  CheckLoginCredentials checkLoginCredentials) {
        this.scanner = scanner;
        this.checkLoginCredentials = checkLoginCredentials;
    }

    public void performLogin() {

        enum LoginState {
            ASK_USERNAME,
            ASK_PASSWORD,
            EXIT
        }

        LoginState currentState = LoginState.ASK_USERNAME;
        String username = "";
        String password;

        while (currentState != LoginState.EXIT) {

            switch (currentState) {
                case ASK_USERNAME -> {
                    System.out.println("Enter your username:");
                    username = scanner.nextLine().trim();
                    if (username.isEmpty()) {
                        System.out.println("Username can´t be empty.");
                    }
                    else {
                        currentState = LoginState.ASK_PASSWORD;
                    }
                }
               case ASK_PASSWORD -> {
                   System.out.println("Enter your password:");
                   password = scanner.nextLine().trim();
                   if (password.isEmpty()) {
                       System.out.println("Password can´t be empty.");
                   }
                   else if (!checkLoginCredentials.checkLoginCredentials(username, password)){
                       System.out.println("Username or password is incorrect! Try again.");
                       currentState = LoginState.ASK_USERNAME;
                   }
                   else if (checkLoginCredentials.checkLoginCredentials(username, password)) {
                       currentState = LoginState.EXIT;
                   }
                }
            }
        }
        System.out.println("Login Successful!");
        System.exit(0);
    }
}