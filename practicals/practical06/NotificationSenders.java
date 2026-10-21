@FunctionalInterface
interface Notifier {
    void send(String msg);
}

interface Urgent {}

class UrgentSMSNotifier implements Notifier, Urgent {
    @Override
    public void send(String msg) {
        System.out.println("[SMS ALERT] " + msg);
    }
}

public class NotificationSenders {
    public static void main(String[] args) {
        Notifier emailNotifier = (msg) -> System.out.println("[EMAIL] " + msg);
        Notifier pushNotifier = (msg) -> System.out.println("[PUSH] " + msg);
        Notifier urgentSms = new UrgentSMSNotifier();

        Notifier[] notifiers = { emailNotifier, pushNotifier, urgentSms };
        String broadcastMessage = "Critical: Server load reached 98%!";

        System.out.println("Broadcasting message across channels:");
        for (Notifier n : notifiers) {
            n.send(broadcastMessage);
            if (n instanceof Urgent) {
                System.out.println("  -> Re-sending critical urgent alert:");
                n.send(broadcastMessage);
            }
        }
    }
}
