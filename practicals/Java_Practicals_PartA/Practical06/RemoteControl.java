interface Switchable {
    void on(); void off();
    default void toggle(){off();on();}
}
class Fan implements Switchable {
    public void on(){System.out.println("Fan ON");}
    public void off(){System.out.println("Fan OFF");}
}
class Light implements Switchable {
    public void on(){System.out.println("Light ON");}
    public void off(){System.out.println("Light OFF");}
}
interface SwitchRule { boolean maySwitchOn(String device,int hour); }
public class RemoteControl {
    public static void main(String[] args) {
        Switchable[] devices={new Fan(),new Light()};
        for(Switchable d:devices)d.toggle();
        SwitchRule rule=new SwitchRule(){public boolean maySwitchOn(String d,int h){return h>=6&&h<=22;}};
        SwitchRule lambda=(d,h)->h>=6&&h<=22;
        System.out.println(rule.maySwitchOn("Fan",20));
        System.out.println(lambda.maySwitchOn("Fan",23));
    }
}
