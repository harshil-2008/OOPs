import java.util.*;
import java.util.function.UnaryOperator;
public class DiscountEngine {
    public static void main(String[] args) {
        List<Double> prices=Arrays.asList(100.0,250.0,500.0);
        Scanner sc=new Scanner(System.in);
        System.out.println("1. 10% off  2. Flat 20 off");
        int choice=sc.nextInt();
        UnaryOperator<Double> rule = choice==1 ? p->p*0.90 : p->Math.max(0,p-20);
        for(double p:prices)System.out.println(p+" -> "+rule.apply(p));
    }
}
