import java.util.Scanner;

public class LoginMain {

    private final Scanner scanner;
    private final PerformLogin performLogin;
    private final PerformRegistration performRegistration;

    public LoginMain(Scanner scanner, IsUsernameAvailable isUsernameAvailable, SaveRegistrationToCSV saveRegistrationToCSV, CheckLoginCredentials checkLoginCredentials) {
        this.scanner = scanner;
        this.performLogin = new PerformLogin(scanner, checkLoginCredentials);
        this.performRegistration = new PerformRegistration(scanner, isUsernameAvailable, saveRegistrationToCSV, checkLoginCredentials);
    }

    public void runLoginMain() {

        enum LoginState {
            INIT,
            ASK_LOGIN,
            ASK_REGISTERED,
            LOGIN,
            REGISTER,
            EXIT
        }

        LoginState currentState = LoginState.INIT;

        while (currentState != LoginState.EXIT) {
            switch (currentState) {
                case INIT -> {
                    System.out.println("Welcome! Do you want to log in?");
                    currentState = LoginState.ASK_LOGIN;
                }
                case ASK_LOGIN -> {
                    String askForLogin = scanner.nextLine();
                    if (askForLogin.equals("yes")) {
                        currentState = LoginState.ASK_REGISTERED;
                    }
                    else if (askForLogin.equals("no")) {
                        currentState = LoginState.EXIT;
                    }
                    else {
                        System.out.println("Please answer 'yes' or 'no'.");
                    }
                }
                case ASK_REGISTERED -> {
                    System.out.println("Are you registered yet?");
                    String askForExistingRegistration = scanner.nextLine();
                    if (askForExistingRegistration.equals("yes")) {
                        currentState = LoginState.LOGIN;
                    }
                    else if (askForExistingRegistration.equals("no")) {
                        currentState = LoginState.REGISTER;
                    }
                    else {
                        System.out.println("Please answer 'yes' or 'no'.");
                    }
                }
                case LOGIN -> {
                    performLogin.performLogin();
                    currentState = LoginState.EXIT;
                }
                case REGISTER -> {
                    performRegistration.performRegistration();
                    currentState = LoginState.ASK_LOGIN;
                }
            }
        }
        System.out.println("Have a nice day!");
        System.exit(0);
    }

    public static void main (String[]args){
       Scanner  scanner = new Scanner(System.in);
       IsUsernameAvailable isUsernameAvailable = new IsUsernameAvailable();
       SaveRegistrationToCSV saveRegistrationToCSV = new SaveRegistrationToCSV();
       CheckLoginCredentials checkLoginCredentials = new CheckLoginCredentials();
       new LoginMain(scanner, isUsernameAvailable, saveRegistrationToCSV, checkLoginCredentials).runLoginMain();
    }
}