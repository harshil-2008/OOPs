public class PasswordDriver {
    public static void main(String[] args) {
        String[] passwords = {"abc", "Abcd1234!", "hello123", "PASSWORD"};
        for (String p : passwords) {
            System.out.println("\\nPassword: " + p);
            System.out.println("Strength: " + PasswordChecker.strength(p));
        }
    }
}
