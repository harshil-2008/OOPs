public class ParallelSum {
    static long total=0;
    static final Object lock=new Object();
    public static void main(String[] args)throws Exception{
        int[] a=new int[1000];for(int i=0;i<a.length;i++)a[i]=i+1;
        Thread[] ts=new Thread[4];
        for(int k=0;k<4;k++){final int start=k*250,end=start+250;
            ts[k]=new Thread(()->{long part=0;for(int i=start;i<end;i++)part+=a[i];
                synchronized(lock){total+=part;}});
            ts[k].start();
        }
        for(Thread t:ts)t.join();
        System.out.println("Parallel sum: "+total);
    }
}
