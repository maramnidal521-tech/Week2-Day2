

public class Main {
    public static void main(String[] args) {

        //shapes
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);

        System.out.println("Circle area = " + circle.calculateArea());
        System.out.println("Rectangle area = " + rectangle.calculateArea());

        //employee
        try
        {
            Employee emp = new Employee("Ahmad", 25, 1200);
            emp.introduce();
            System.out.println("Employee pay = " + emp.calculatePay());
        }
        catch (InvalidAgeException e)
        {
            System.out.println("Caught Exception: " + e.getMessage());
        }

        //exception
        try
        {
            Person p1 = new Person("Mona", 25);
            p1.introduce();

            Person p2 = new Person("Ali", -5);
            p2.introduce();
        }
        catch (InvalidAgeException e)
        {
            System.out.println("Caught Exception: " + e.getMessage());
        }
    }
}