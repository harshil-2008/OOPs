public class DeadlockDemo {
    static final Object A=new Object(),B=new Object();
    public static void main(String[] args)throws Exception{
        Thread t1=new Thread(()->lockInOrder(A,B),"T1");
        Thread t2=new Thread(()->lockInOrder(B,A),"T2");
        t1.start();t2.start();t1.join();t2.join();
        System.out.println("Completed without deadlock using consistent lock order.");
    }
    static void lockInOrder(Object x,Object y){
        Object first=A,second=B;
        synchronized(first){synchronized(second){System.out.println(Thread.currentThread().getName()+" completed");}}
    }
}
