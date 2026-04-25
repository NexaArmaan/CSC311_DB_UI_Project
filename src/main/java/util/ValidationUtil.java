package util;

public class ValidationUtil {

    public static boolean isValidName(String name) {
        return name != null && name.matches("^[A-Za-z][A-Za-z' -]{1,24}$");
    }

    public static boolean isValidEmail(String email) {
        return email != null && email.matches("^[A-Za-z0-9._%+-]+@farmingdale\\.edu$");
    }

    public static boolean isValidZip(String zip) {
        return zip != null && zip.matches("^\\d{5}$");
    }

    public static boolean isValidUsername(String username) {
        return username != null && username.matches("^[A-Za-z][A-Za-z0-9_]{4,19}$");
    }

    public static boolean isValidPassword(String password) {
        return password != null &&
                password.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{8,}$");
    }
}
