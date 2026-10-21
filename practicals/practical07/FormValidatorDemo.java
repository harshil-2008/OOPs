import java.lang.annotation.*;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface NotBlank {
    String message() default "Field cannot be blank";
}

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface MaxLength {
    int value();
    String message() default "Exceeds maximum allowed length";
}

class SignupForm {
    @NotBlank(message = "Username is required")
    @MaxLength(value = 10, message = "Username cannot exceed 10 characters")
    private String username;

    @NotBlank(message = "Email is required")
    private String email;

    public SignupForm(String username, String email) {
        this.username = username;
        this.email = email;
    }
}

public class FormValidatorDemo {
    public static List<String> validate(Object obj) throws IllegalAccessException {
        List<String> errors = new ArrayList<>();
        Class<?> clazz = obj.getClass();

        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true);
            Object value = field.get(obj);

            if (field.isAnnotationPresent(NotBlank.class)) {
                NotBlank nb = field.getAnnotation(NotBlank.class);
                if (value == null || value.toString().trim().isEmpty()) {
                    errors.add(field.getName() + ": " + nb.message());
                }
            }

            if (field.isAnnotationPresent(MaxLength.class)) {
                MaxLength ml = field.getAnnotation(MaxLength.class);
                if (value != null && value.toString().length() > ml.value()) {
                    errors.add(field.getName() + ": " + ml.message() + " (max=" + ml.value() + ")");
                }
            }
        }
        return errors;
    }

    public static void main(String[] args) throws IllegalAccessException {
        SignupForm validForm = new SignupForm("Harshil", "harshil@depstar.ac.in");
        SignupForm invalidForm = new SignupForm("VeryLongUsernameExceedingLimit", "");

        System.out.println("Validating validForm: " + validate(validForm));
        System.out.println("Validating invalidForm: " + validate(invalidForm));
    }
}
