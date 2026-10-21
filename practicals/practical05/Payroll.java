abstract class Employee {
    protected String name;
    protected String id;

    public Employee(String name, String id) {
        this.name = name;
        this.id = id;
    }

    abstract double monthlySalary();

    public String getName() { return name; }
    public String getId() { return id; }
}

class FullTime extends Employee {
    private double fixedSalary;

    public FullTime(String name, String id, double fixedSalary) {
        super(name, id);
        this.fixedSalary = fixedSalary;
    }

    @Override
    double monthlySalary() { return fixedSalary; }
}

class PartTime extends Employee {
    private double hours;
    private double rate;

    public PartTime(String name, String id, double hours, double rate) {
        super(name, id);
        this.hours = hours;
        this.rate = rate;
    }

    @Override
    double monthlySalary() { return hours * rate; }
}

class Intern extends Employee {
    private double stipend;

    public Intern(String name, String id, double stipend) {
        super(name, id);
        this.stipend = stipend;
    }

    @Override
    double monthlySalary() { return stipend; }
}

public class Payroll {
    public static void main(String[] args) {
        Employee[] employees = {
            new FullTime("Rajesh Sharma", "EMP101", 65000),
            new PartTime("Anita Desai", "EMP102", 40, 500),
            new Intern("Harshil Prajapati", "EMP103", 15000),
            new FullTime("Sneha Verma", "EMP104", 72000)
        };

        double totalPayroll = 0;

        System.out.println("===== Payroll Processing =====");
        for (Employee emp : employees) {
            double sal = emp.monthlySalary();
            totalPayroll += sal;

            String note = "";
            if (emp instanceof Intern) {
                note = " [Note: Academic Internship Evaluation Pending]";
            }

            System.out.printf("%-8s | %-18s | Salary: Rs. %8.2f%s%n",
                              emp.getId(), emp.getName(), sal, note);
        }

        System.out.printf("\nTotal Monthly Payroll Expense: Rs. %.2f%n", totalPayroll);
    }
}
