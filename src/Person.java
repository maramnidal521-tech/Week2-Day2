


public class Person
{
    private String  name;
    private int age;

    public Person(String name, int age) throws InvalidAgeException
    {
        if (age<0)
        {
            throw new InvalidAgeException("Age cannot be negative: " + age);
        }
        this.name = name;
        this.age = age;
    }

    //public void setName(String name){this.name=name;}
    public String getName(){return name;}

    //public void setAge(int age){this.age=age;}
    public int getAge(){return age;}


    public void introduce()
    {
        System.out.println("I am "+name+" and i am "+age+" years old");
    }

}