abstract class MediaItem {
    String title; int lateDays;
    MediaItem(String title,int lateDays){this.title=title;this.lateDays=lateDays;}
    abstract double lateFee();
}
class Book extends MediaItem {
    Book(String t,int d){super(t,d);}
    double lateFee(){return lateDays*2.0;}
}
class DVD extends MediaItem {
    DVD(String t,int d){super(t,d);}
    double lateFee(){return lateDays*5.0;}
}
class Magazine extends MediaItem {
    Magazine(String t,int d){super(t,d);}
    double lateFee(){return lateDays*1.0;}
}
public class MediaLateFee {
    public static void main(String[] args) {
        MediaItem[] items={new Book("Java",3),new DVD("Film",2),new Magazine("Tech",4)};
        double total=0;
        for(MediaItem m:items){System.out.println(m.title+": "+m.lateFee());total+=m.lateFee();}
        System.out.println("Total fees: "+total);
    }
}
