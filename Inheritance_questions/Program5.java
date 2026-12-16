class Person{
    int age;
    String name;

    public Person(String name,int age) {
        this.age=age;
        this.name=name;
    }
    void display(){
        System.out.println("Name:"+name);
        System.out.println("Age:"+age);
    }
    
}
class Student extends Person{
    long roll_no;
    String dpt;

    public Student(String name,int age,long roll_no,String dpt) {
        super(name,age);
        this.roll_no=roll_no;
        this.dpt=dpt;
    }
    void display(){
        System.out.println("Name:"+name);
        System.out.println("Age:"+age);
        System.out.println("Roll Number:"+roll_no);
        System.out.println("Department:"+dpt);
    }
}

class GraduateStudent extends Student{
    double cgpa;
    String t_title;

    public GraduateStudent(String name,int age,long roll_no,String dpt,double cgpa,String t_title) {
        super(name,age,roll_no,dpt);
        this.cgpa=cgpa;
        this.t_title=t_title;
    }
    void display(){
        System.out.println("Name:"+name);
        System.out.println("Age:"+age);
        System.out.println("Roll Number:"+roll_no);
        System.out.println("Department:"+dpt);
        System.out.println("Thesis Title:"+t_title);
        if(cgpa >= 8.5){
            System.out.println("Distinction");
        }else if(cgpa >= 7){
            System.out.println("First class");
        }else{
            System.out.println("Pass");
        }
    }
    
}
public class Program5 {
    public static void main(String[] args) {
        GraduateStudent g = new GraduateStudent("vinai",20,182,"CSE",9.19,"Quantum computing");
        g.display();
    }
}
