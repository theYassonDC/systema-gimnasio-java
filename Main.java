import interfaces.Login;

public class Main {
    private static String urlIcon = "/images/olympusgym_logo.png";

    public static void main(String[] args) {
        Login loginWindow = new Login(urlIcon);
        loginWindow.loginWindow();
    }
}
