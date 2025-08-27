

public class Employee extends Person implements Payable
{
    private double salary;


    public Employee(String name, int age, double salary) throws InvalidAgeException
    {
        super(name, age);   //person constructor
        this.salary = salary;
    }

    public void setSalary(double salary)
    {this.salary = salary;}

    public double getSalary()
    {return salary;}

    public void work()
    {
        System.out.println("Hello i am working");
    }

    @Override
    public void introduce()
    {
        System.out.println(getName()+" is an employee with age "+getAge()+" and he earns "+salary);
    }

    @Override
    public double calculatePay()
    {
        return salary;
    }
}
