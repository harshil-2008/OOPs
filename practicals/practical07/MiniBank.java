import java.lang.annotation.*;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@interface Id {}

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@interface Positive {
    String message() default "must be > 0";
}

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@interface MaxLength {
    int value();
}

class Account {
    @Id
    private String accountNumber;

    @MaxLength(30)
    private String ownerName;

    @Positive
    private long balance;

    public Account(String accNo, String owner, long balance) {
        this.accountNumber = accNo;
        this.ownerName = owner;
        this.balance = balance;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getOwnerName() { return ownerName; }
    public long getBalance() { return balance; }

    @Override
    public String toString() {
        return accountNumber + " | " + ownerName + " | Bal: " + balance;
    }
}

class AnnotationValidator {
    public static String[] validate(Object obj) {
        List<String> errors = new ArrayList<>();
        Class<?> clazz = obj.getClass();

        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true);
            try {
                Object val = field.get(obj);

                if (field.isAnnotationPresent(Positive.class)) {
                    Positive pos = field.getAnnotation(Positive.class);
                    if (val instanceof Number num && num.longValue() <= 0) {
                        errors.add(field.getName() + " " + pos.message());
                    }
                }

                if (field.isAnnotationPresent(MaxLength.class)) {
                    MaxLength ml = field.getAnnotation(MaxLength.class);
                    if (val != null && val.toString().length() > ml.value()) {
                        errors.add(field.getName() + " length exceeds maximum of " + ml.value());
                    }
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        return errors.toArray(new String[0]);
    }
}

public class MiniBank {
    public static void main(String[] args) {
        System.out.println("===== MiniBank Annotation & Reflection Validation =====");

        Account invalidAccount = new Account("AC0001", "Harshil Prajapati", -100);
        Account validAccount = new Account("AC0002", "Harshil Prajapati", 5000);

        System.out.println("Validating invalid account (balance = -100):");
        String[] errors = AnnotationValidator.validate(invalidAccount);
        if (errors.length > 0) {
            for (String err : errors) {
                System.out.println("Validation Error: " + err);
            }
        } else {
            System.out.println("Account is valid.");
        }

        System.out.println("\nValidating valid account (balance = 5000):");
        String[] validErrors = AnnotationValidator.validate(validAccount);
        if (validErrors.length > 0) {
            for (String err : validErrors) {
                System.out.println("Validation Error: " + err);
            }
        } else {
            System.out.println("No errors found. Account is fully valid!");
        }
    }
}
