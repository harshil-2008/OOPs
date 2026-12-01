class Cinema {
    private int seatsLeft=5, booked=0;
    synchronized void book(String name){
        if(seatsLeft>0){seatsLeft--;booked++;System.out.println(name+" booked");}
        else System.out.println(name+" failed");
    }
    int booked(){return booked;}
}
public class SeatBooking {
    public static void main(String[] args)throws Exception{
        Cinema c=new Cinema();Thread[] t=new Thread[10];
        for(int i=0;i<t.length;i++){final int n=i+1;t[i]=new Thread(()->c.book("User "+n));t[i].start();}
        for(Thread x:t)x.join();
        System.out.println("Successful bookings: "+c.booked());
    }
}
