class Employee{
    int employee_Id;
    String emp_name;

    public Employee(int employee_Id,String emp_name) {
        this.employee_Id=employee_Id;
        this.emp_name=emp_name;
    }
    
    protected double calculateSalary(){
        return 0.0;
    }
}
class PermanentEmployee extends Employee{
    double basic_salary;
    public PermanentEmployee(int employee_Id,String emp_name,double basic_salary) {
        super(employee_Id, emp_name);
        this.basic_salary=basic_salary;
    }
    protected double calculateSalary(){
        double salary = basic_salary+(basic_salary*0.20)+(basic_salary*0.10);
        return salary;
    }
    

}

class ContractEmployee extends Employee{
    double d_wage;
    int w_days;
    public ContractEmployee(int employee_Id,String emp_name,double d_wage,int w_days){
        super(employee_Id, emp_name);
        this.d_wage=d_wage;
        this.w_days=w_days;
    }
    protected double calculateSalary(){
        double salary = w_days*d_wage;
        return salary;
    }

}

class Intern extends Employee{

    public Intern(int employee_Id,String emp_name) {
        super(employee_Id, emp_name);
    }
    protected double calculateSalary(){
        return 12000.0;
    }
    

}
public class Program11{
    public static void main(String[] args) {
        Employee e1 = new ContractEmployee(101, "vinai",2000, 30);
        Employee e2 = new PermanentEmployee(101, "saraneesh", 30000);
        Employee e3 = new Intern(2001, "priyadharshan");
        System.out.println("Contract employee "+e1.calculateSalary());
        System.out.println("Permanent Employee"+e2.calculateSalary());
        System.out.println("Intern :"+e3.calculateSalary());
    }
}