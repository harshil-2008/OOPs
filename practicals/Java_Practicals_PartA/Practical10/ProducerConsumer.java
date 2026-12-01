import java.util.*;
class Buffer {
    Queue<Integer> q=new LinkedList<>();
    synchronized void put(int n)throws InterruptedException{
        while(q.size()==3)wait();
        q.add(n);System.out.println("Produced "+n);notifyAll();
    }
    synchronized int take()throws InterruptedException{
        while(q.isEmpty())wait();
        int n=q.remove();System.out.println("Consumed "+n);notifyAll();return n;
    }
}
public class ProducerConsumer {
    public static void main(String[] args)throws Exception{
        Buffer b=new Buffer();
        Thread producer=new Thread(()->{try{for(int i=1;i<=10;i++)b.put(i);}catch(Exception e){}});
        Thread consumer=new Thread(()->{try{for(int i=1;i<=10;i++)b.take();}catch(Exception e){}});
        producer.start();consumer.start();producer.join();consumer.join();
    }
}
