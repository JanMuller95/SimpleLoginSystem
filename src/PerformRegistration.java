import java.util.Scanner;

public class PerformRegistration {

    private final Scanner scanner;
    private final IsUsernameAvailable isUsernameAvailable;
    private final SaveRegistrationToCSV saveRegistrationToCSV;
    private final PerformLogin performLogin;

    public PerformRegistration (Scanner scanner, IsUsernameAvailable isUsernameAvailable,  SaveRegistrationToCSV saveRegistrationToCSV, CheckLoginCredentials checkLoginCredentials) {
        this.scanner = scanner;
        this.isUsernameAvailable = isUsernameAvailable;
        this.saveRegistrationToCSV = saveRegistrationToCSV;
        this.performLogin = new PerformLogin (scanner, checkLoginCredentials);
    }

    public void performRegistration() {

        enum LoginState {
            INIT,
            ASK_LOGIN,
            ASK_FOR_NEW_REGISTRATION,
            REGISTRATION,
            EXIT
        }

        LoginState currentState = LoginState.INIT;
        while (currentState != LoginState.EXIT) {
            switch (currentState) {
                case INIT -> {
                    System.out.println("Do you want to register a new user?");
                    currentState = LoginState.ASK_FOR_NEW_REGISTRATION;
                }
                case ASK_FOR_NEW_REGISTRATION -> {
                    String askForNewRegistration = scanner.nextLine();
                    if (askForNewRegistration.equals("yes")) {
                        currentState = LoginState.REGISTRATION;
                    }
                    else if (askForNewRegistration.equals("no")) {
                        currentState = LoginState.EXIT;
                    }
                    else {
                        System.out.println("Please answer 'yes' or 'no'.");
                    }
                }
                case REGISTRATION -> {
                    String newUsername;
                    while (true) {
                        System.out.println("Enter your username:");
                        newUsername = scanner.nextLine().trim();
                        if (newUsername.isEmpty()) {
                            System.out.println("Username can´t be empty.");
                            continue;
                        }
                        else if (!isUsernameAvailable.isUsernameAvailable(newUsername)) {
                            System.out.println("This username is already taken. Choose another one:");
                            continue;
                        }
                        break;
                    }
                    String newPassword;
                    while (true) {
                        System.out.println("Enter your password:");
                        newPassword = scanner.nextLine().trim();
                        if (newPassword.isEmpty()) {
                            System.out.println("Password can´t be empty");
                            continue;
                        }
                        break;
                    }
                    while (true) {
                        System.out.println("Enter your password again:");
                        String passwordConfirmation = scanner.nextLine().trim();
                        if (!passwordConfirmation.equals(newPassword)) {
                            System.out.println("Passwords don´t match. Try again.");
                            continue;
                        }
                        break;
                    }
                    saveRegistrationToCSV.saveRegistrationToCSV(newUsername, newPassword);
                    currentState = LoginState.ASK_LOGIN;
                }
                case ASK_LOGIN -> {
                    System.out.println("Do you want to log in?");
                    String askForLogin = scanner.nextLine();
                    if (askForLogin.equals("yes")) {
                        performLogin.performLogin();
                    }
                    else if (askForLogin.equals("no")) {
                        currentState = LoginState.EXIT;
                    }
                    else {
                        System.out.println("Please answer 'yes' or 'no'.");
                    }
                }
            }
        }
        System.out.println("Have a nice day!");
        System.exit(0);
    }
}