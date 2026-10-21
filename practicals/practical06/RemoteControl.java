interface Switchable {
    void on();
    void off();

    default void toggle(boolean currentState) {
        if (currentState) off();
        else on();
    }
}

class Fan implements Switchable {
    @Override public void on() { System.out.println("Fan is spinning fast."); }
    @Override public void off() { System.out.println("Fan is stopped."); }
}

class Light implements Switchable {
    @Override public void on() { System.out.println("Light is illuminating the room."); }
    @Override public void off() { System.out.println("Light is switched off."); }
}

@FunctionalInterface
interface DeviceScheduleRule {
    boolean canOperate(Switchable device, int hour);
}

public class RemoteControl {
    public static void main(String[] args) {
        Switchable[] devices = { new Fan(), new Light() };

        System.out.println("--- Toggling all devices ---");
        for (Switchable dev : devices) {
            dev.toggle(false);
            dev.toggle(true);
        }

        // 1. Anonymous class rule: operates between 6 AM and 10 PM
        DeviceScheduleRule anonymousRule = new DeviceScheduleRule() {
            @Override
            public boolean canOperate(Switchable device, int hour) {
                return hour >= 6 && hour <= 22;
            }
        };

        // 2. Lambda rule: night saver rule (operates only after 8 PM)
        DeviceScheduleRule lambdaRule = (device, hour) -> (hour >= 20 || hour <= 6);

        int currentHour = 21;
        System.out.println("\nChecking operating permissions at hour: " + currentHour);
        System.out.println("Anonymous daytime rule allows Fan: " + anonymousRule.canOperate(devices[0], currentHour));
        System.out.println("Lambda night-saver rule allows Fan : " + lambdaRule.canOperate(devices[0], currentHour));
    }
}
