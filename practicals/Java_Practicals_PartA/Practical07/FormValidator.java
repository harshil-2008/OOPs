import java.lang.annotation.*;
import java.lang.reflect.*;
import java.util.*;
@Retention(RetentionPolicy.RUNTIME) @Target(ElementType.FIELD) @interface NotBlank {}
@Retention(RetentionPolicy.RUNTIME) @Target(ElementType.FIELD) @interface MaxLength { int value(); }
class SignupForm {
    @NotBlank String name;
    @NotBlank @MaxLength(12) String username;
    SignupForm(String n,String u){name=n;username=u;}
}
public class FormValidator {
    static List<String> validate(Object obj) throws IllegalAccessException {
        List<String> errors=new ArrayList<>();
        for(Field f:obj.getClass().getDeclaredFields()){
            f.setAccessible(true); Object value=f.get(obj);
            if(f.isAnnotationPresent(NotBlank.class) &&
               (value==null || value.toString().trim().isEmpty())) errors.add(f.getName()+" must not be blank");
            MaxLength max=f.getAnnotation(MaxLength.class);
            if(max!=null && value!=null && value.toString().length()>max.value())
                errors.add(f.getName()+" exceeds "+max.value()+" characters");
        }
        return errors;
    }
    public static void main(String[] args) throws Exception {
        System.out.println(validate(new SignupForm("","verylongusername")));
    }
}
