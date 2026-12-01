public class PasswordChecker {
    public static String strength(String pw) {
        int score = 0;
        if (pw.length() >= 8) { score++; System.out.println("Length: passed"); }
        if (pw.matches(".*[A-Z].*")) { score++; System.out.println("Uppercase: passed"); }
        if (pw.matches(".*[0-9].*")) { score++; System.out.println("Digit: passed"); }
        if (pw.matches(".*[^a-zA-Z0-9].*")) { score++; System.out.println("Special: passed"); }
        return score <= 1 ? "Weak" : score <= 3 ? "Medium" : "Strong";
    }
}
