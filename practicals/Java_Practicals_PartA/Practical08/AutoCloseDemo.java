class DemoResource implements AutoCloseable {
    public void use(){System.out.println("Resource in use");}
    public void close(){System.out.println("Resource closed");}
}
public class AutoCloseDemo {
    public static void main(String[] args) {
        try(DemoResource r=new DemoResource()){
            r.use();
            throw new RuntimeException("Sample error");
        }catch(RuntimeException e){System.out.println("Caught: "+e.getMessage());}
    }
}
