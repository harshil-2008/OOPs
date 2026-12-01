import java.lang.annotation.*;
import java.lang.reflect.*;
@Retention(RetentionPolicy.RUNTIME) @Target(ElementType.FIELD) @interface Column { String name(); }
class PersonRow {
    @Column(name="name") String name;
    @Column(name="age") int age;
    public String toString(){return name+" "+age;}
}
public class ColumnMapper {
    public static void main(String[] args) throws Exception {
        String[] headers={"age","name"}, data={"21","Harsh"};
        PersonRow p=new PersonRow();
        for(Field f:PersonRow.class.getDeclaredFields()){
            Column c=f.getAnnotation(Column.class);
            for(int i=0;i<headers.length;i++) if(headers[i].equals(c.name())){
                f.setAccessible(true);
                if(f.getType()==int.class)f.setInt(p,Integer.parseInt(data[i]));
                else f.set(p,data[i]);
            }
        }
        System.out.println(p);
    }
}
