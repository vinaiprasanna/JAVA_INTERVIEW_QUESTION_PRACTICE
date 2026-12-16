class Employee{
    int emp_id;
    String name;
    double basic_salary;
    
    public Employee()
    {}
    
    public Employee(int emp_id,String name,double basic_salary) {
        this.emp_id=emp_id;
        this.name=name;
        this.basic_salary=basic_salary;
    }
    
    
}
class Manager extends Employee{
    int team_size;
    double bonous;
    
    public Manager()
    {super();}

    public Manager(int emp_id,String name,double basic_salary,int team_size,int bonous) {
        super(emp_id,name,basic_salary);
        this.team_size=team_size;
        this.bonous=bonous;
    }

    double salary = basic_salary+(basic_salary * (bonous/100.0));
    
    void print_details(){
        System.out.println("Name:"+name);
        System.out.println("Employee ID:"+emp_id);
        System.out.println("team size: "+team_size);
        System.out.println("Salary"+salary);
    }
    
}
public class Program2 {
    public static void main(String[] args) {
        Manager m1 = new Manager();
        Manager m = new Manager(101,"vinai",38000.0,2,10);
        
        m.print_details();
        m1.print_details();
    }
}
