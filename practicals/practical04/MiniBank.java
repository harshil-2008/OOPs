import java.util.regex.Pattern;

class Validator {
    private static final Pattern MOBILE_PATTERN = Pattern.compile("^[6-9][0-9]{9}$");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    private static final Pattern PAN_PATTERN = Pattern.compile("^[A-Z]{5}[0-9]{4}[A-Z]{1}$");
    private static final Pattern IFSC_PATTERN = Pattern.compile("^[A-Z]{4}0[A-Z0-9]{6}$");

    public static boolean isValidMobile(String mobile) {
        return mobile != null && MOBILE_PATTERN.matcher(mobile).matches();
    }

    public static boolean isValidEmail(String email) {
        return email != null && EMAIL_PATTERN.matcher(email).matches();
    }

    public static boolean isValidPan(String pan) {
        return pan != null && PAN_PATTERN.matcher(pan).matches();
    }

    public static boolean isValidIfsc(String ifsc) {
        return ifsc != null && IFSC_PATTERN.matcher(ifsc).matches();
    }
}

enum TransactionType {
    DEPOSIT, WITHDRAW, TRANSFER
}

record Command(TransactionType type, String accountNumber, long amount) {}

class CommandParser {
    public static Command parse(String line) {
        String[] parts = line.trim().split("\\s+");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Invalid command format. Expected: TYPE ACC_NUM AMOUNT");
        }
        TransactionType type = TransactionType.valueOf(parts[0].toUpperCase());
        String acc = parts[1];
        long amt = Long.parseLong(parts[2]);
        return new Command(type, acc, amt);
    }
}

class StatementFormatter {
    public static String buildStatement(String accNo, String owner, long balance) {
        StringBuilder sb = new StringBuilder();
        sb.append("-------------------------------------\n");
        sb.append("           ACCOUNT STATEMENT         \n");
        sb.append("-------------------------------------\n");
        sb.append("Account Number : ").append(accNo).append("\n");
        sb.append("Account Holder : ").append(owner).append("\n");
        sb.append("Current Balance: Rs. ").append(balance).append("\n");
        sb.append("Status         : Active\n");
        sb.append("-------------------------------------\n");
        return sb.toString();
    }
}

public class MiniBank {
    public static void main(String[] args) {
        System.out.println("--- Testing Validators ---");
        System.out.println("isValidMobile('9876543210') : " + Validator.isValidMobile("9876543210"));
        System.out.println("isValidMobile('12345')      : " + Validator.isValidMobile("12345"));
        System.out.println("isValidEmail('abc@xyz.com') : " + Validator.isValidEmail("abc@xyz.com"));
        System.out.println("isValidEmail('invalid-mail') : " + Validator.isValidEmail("invalid-mail"));
        System.out.println("isValidPan('ABCDE1234F')    : " + Validator.isValidPan("ABCDE1234F"));
        System.out.println("isValidPan('12345')         : " + Validator.isValidPan("12345"));
        System.out.println("isValidIfsc('SBIN0001234')  : " + Validator.isValidIfsc("SBIN0001234"));
        System.out.println("isValidIfsc('SBIN123')      : " + Validator.isValidIfsc("SBIN123"));

        System.out.println("\n--- Testing Command Parser ---");
        String inputCmd = "DEPOSIT AC0001 500";
        Command cmd = CommandParser.parse(inputCmd);
        System.out.println("Input: " + inputCmd);
        System.out.println("Parsed -> Type: " + cmd.type() + ", Account: " + cmd.accountNumber() + ", Amount: " + cmd.amount());

        System.out.println("\n--- Testing StatementFormatter ---");
        System.out.print(StatementFormatter.buildStatement("AC0001", "Harshil Prajapati", 25000));
    }
}
