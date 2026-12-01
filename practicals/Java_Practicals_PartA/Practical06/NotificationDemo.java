interface Notifier { void send(String message); }
interface Urgent { }
class UrgentEmail implements Notifier, Urgent {
    public void send(String m){System.out.println("Urgent email: "+m);}
}
class SmsSender implements Notifier {
    public void send(String m){System.out.println("SMS: "+m);}
}
public class NotificationDemo {
    public static void main(String[] args) {
        Notifier[] senders={new UrgentEmail(),new SmsSender(),
            m->System.out.println("Email: "+m)};
        for(Notifier n:senders){
            n.send("Meeting at 5");
            if(n instanceof Urgent)n.send("REMINDER: Meeting at 5");
        }
    }
}
