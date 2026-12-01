import java.util.*;
class DivideByZeroException extends Exception {
    DivideByZeroException(){super("Cannot divide by zero");}
}
public class GuardedCalculator {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        while(true){
            try{
                System.out.print("Enter first number: "); double a=Double.parseDouble(sc.nextLine());
                System.out.print("Enter operator (+ - * /): "); String op=sc.nextLine();
                System.out.print("Enter second number: "); double b=Double.parseDouble(sc.nextLine());
                double result;
                if(op.equals("/")&&b==0)throw new DivideByZeroException();
                result=switch(op){case "+"->a+b;case "-"->a-b;case "*"->a*b;case "/"->a/b;default->throw new IllegalArgumentException("Invalid operator");};
                System.out.println("Result: "+result); break;
            }catch(NumberFormatException e){System.out.println("Please enter valid numbers.");}
             catch(DivideByZeroException|IllegalArgumentException e){System.out.println(e.getMessage());}
            finally{System.out.println("Calculation attempt completed.");}
        }
    }
}
