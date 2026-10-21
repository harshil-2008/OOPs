import java.lang.annotation.*;
import java.lang.reflect.Method;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface Run {}

class MiniTestSuite {
    @Run
    public void testDatabaseConnection() {
        System.out.println("  -> testDatabaseConnection PASSED");
    }

    public void helperMethod() {
        System.out.println("  -> helperMethod (Not a test)");
    }

    @Run
    public void testAuthentication() {
        System.out.println("  -> testAuthentication PASSED");
    }

    @Run
    public void testTransactionAudit() {
        System.out.println("  -> testTransactionAudit PASSED");
    }
}

public class MiniTestRunner {
    public static void main(String[] args) {
        MiniTestSuite suite = new MiniTestSuite();
        Class<?> clazz = suite.getClass();
        int testsRun = 0;

        System.out.println("Running reflection-based test runner on: " + clazz.getSimpleName());
        for (Method method : clazz.getDeclaredMethods()) {
            if (method.isAnnotationPresent(Run.class)) {
                try {
                    System.out.println("Executing @Run method: " + method.getName());
                    method.invoke(suite);
                    testsRun++;
                } catch (Exception e) {
                    System.out.println("Test failed: " + e.getMessage());
                }
            }
        }

        System.out.println("\nTotal @Run tests executed successfully: " + testsRun);
    }
}
