import java.util.regex.Pattern;

public class PasswordChecker {
    private static final Pattern UPPER = Pattern.compile(".*[A-Z].*");
    private static final Pattern DIGIT = Pattern.compile(".*[0-9].*");
    private static final Pattern SPECIAL = Pattern.compile(".*[^a-zA-Z0-9].*");

    public static String strength(String pw) {
        int passed = 0;
        if (pw.length() >= 8) passed++;
        if (UPPER.matcher(pw).matches()) passed++;
        if (DIGIT.matcher(pw).matches()) passed++;
        if (SPECIAL.matcher(pw).matches()) passed++;

        if (passed <= 1) return "Weak";
        if (passed <= 3) return "Medium";
        return "Strong";
    }

    public static void printDetails(String pw) {
        boolean len = pw.length() >= 8;
        boolean up = UPPER.matcher(pw).matches();
        boolean dig = DIGIT.matcher(pw).matches();
        boolean sp = SPECIAL.matcher(pw).matches();

        System.out.println("Password: '" + pw + "'");
        System.out.println("  Length >= 8: " + len + ", Upper: " + up + ", Digit: " + dig + ", Special: " + sp);
        System.out.println("  Result: " + strength(pw));
    }

    public static void main(String[] args) {
        System.out.println("===== Password Strength Checker =====");
        printDetails("abc");
        printDetails("Abcdefgh");
        printDetails("Abcd1234");
        printDetails("Abcd1234!");
    }
}
