import java.util.*;
class Person{
    String name;
    void display(){
        System.out.print("welcome "+name);
    }
}
class Students extends Person{
    void get(){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your name:");
        name=sc.nextLine();
        sc.close();
    }
}
class Marks extends Students{
    void printing(){
        System.out.print("hi "+name+"your mark is 100");
    }
}

public class Program1{
    public static void main(String[] args) {
        Students s =new Students();
        Students s1 =new Students();
        //s.get();
        //s.name="rathish";
        //s1.display();
        //s.display();
        Marks m = new Marks();
        m.name = "vinai";
        m.get();
        m.display();
        m.printing();

    }
    
}