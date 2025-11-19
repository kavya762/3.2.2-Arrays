/*
 * Activity 3.2.2
 */
import java.util.ArrayList;

public class ArrayListPerson
{  
  public static void main(String[] args)
  { 
    ArrayList<Person> newList = new ArrayList<Person>();

    newList.add(new Person("Mike", 18, 72.5));
    newList.add(new Person("Sarah", 20, 64.2));
    newList.add(new Person("Leo", 17, 70.0));

    // newList.add("My cousin");
    // ERROR: "My cousin" is a String. The ArrayList stores Person objects only, 
    // so Java does not allow adding incompatible types.

    for (Person p : newList)
    {
      System.out.println(p.getName());
    }
  }
}

// Person class inside SAME FILE
class Person
{
  private String name;
  private int age;
  private double height;

  public Person(String n, int a, double h)
  {
    name = n;
    age = a;
    height = h;
  }

  public String getName() { return name; }
  public int getAge() { return age; }
  public double getHeight() { return height; }
}
