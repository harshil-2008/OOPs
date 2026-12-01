import java.lang.annotation.*;
import java.lang.reflect.*;
@Retention(RetentionPolicy.RUNTIME) @Target(ElementType.METHOD) @interface Run {}
class SampleTests {
    @Run public void first(){System.out.println("First test");}
    @Run public void second(){System.out.println("Second test");}
    public void ignored(){System.out.println("Not run");}
}
public class MiniTestRunner {
    public static void main(String[] args) throws Exception {
        Object test=new SampleTests(); int count=0;
        for(Method m:test.getClass().getDeclaredMethods())
            if(m.isAnnotationPresent(Run.class)){m.invoke(test);count++;}
        System.out.println("Tests run: "+count);
    }
}
