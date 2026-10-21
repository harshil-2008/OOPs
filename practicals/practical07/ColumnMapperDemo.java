import java.lang.annotation.*;
import java.lang.reflect.Field;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@interface Column {
    String name();
}

class UserRecord {
    @Column(name = "user_id")
    private String id;

    @Column(name = "full_name")
    private String name;

    @Column(name = "user_email")
    private String email;

    @Override
    public String toString() {
        return "UserRecord[id=" + id + ", name=" + name + ", email=" + email + "]";
    }
}

public class ColumnMapperDemo {
    public static <T> T mapRow(Class<T> clazz, String[] headers, String[] data) throws Exception {
        T instance = clazz.getDeclaredConstructor().newInstance();
        for (Field field : clazz.getDeclaredFields()) {
            if (field.isAnnotationPresent(Column.class)) {
                Column col = field.getAnnotation(Column.class);
                String colName = col.name();
                for (int i = 0; i < headers.length; i++) {
                    if (headers[i].equalsIgnoreCase(colName)) {
                        field.setAccessible(true);
                        field.set(instance, data[i]);
                        break;
                    }
                }
            }
        }
        return instance;
    }

    public static void main(String[] args) throws Exception {
        String[] headers = { "user_id", "full_name", "user_email" };
        String[] dataRow = { "25DCE093", "Harshil Prajapati", "harshil@charusat.edu.in" };

        UserRecord user = mapRow(UserRecord.class, headers, dataRow);
        System.out.println("Populated Entity via @Column reflection:");
        System.out.println(user);
    }
}
