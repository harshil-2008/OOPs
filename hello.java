interface A
{
    int a = 20;

    public void display()
    {
        System.out.println("A value: " + a);
    }
}

interface B implements A
{
    float b = 12.5f;

    public void display()
    {
        System.out.println("B value: " + b);
    }
}

interface C implements A
{
    double c = 12.5;

    public void display()
    {
        System.out.println("C value: " + c);
    }
}

class D implements B,C
{
    long d = 50L;

    public void display()
    {
        System.out.println("D value: " + d);
    }
}

public class Hello extends D
{
    static void calculate(Displayable[] values)
    {
        for (Displayable value : values)
        {
            value.display();
        }
    }

    public static void main(String[] args)
    {
        Displayable[] values = {new A(), new B(), new C(), new D()};
        calculate(values);
    }
}