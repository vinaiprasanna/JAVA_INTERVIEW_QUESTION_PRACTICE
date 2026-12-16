class Vehicles{
    String reg_no;
    String brand;
    double rent;
    public Vehicles(){
        reg_no=null;
        brand=null;
        rent=1000.0;
    }
    public Vehicles(String reg_no,String brand,double rent){
        this.reg_no=reg_no;
        this.brand=brand;
        this.rent=rent;
    }
}
class Car extends Vehicles{
    int seat;
    boolean ac;
    public Car(){
        super();
        seat=4;
        ac=false;
    }
    public Car(String reg_no,String brand,double rent,int seat,boolean ac){
        super(reg_no, brand, rent);
        this.seat=seat;
        this.ac=ac;
    }
    public Car(Vehicles vc,int seat,boolean ac){
        this.reg_no=vc.reg_no;
        this.brand=vc.brand;
        this.rent=vc.rent;
        this.seat=seat;
        this.ac=ac;
    }
    void rent_car(int n){
        double amount;
        System.out.println("Regestration Number:"+reg_no);
        System.out.println("Car brand: "+brand);
        System.out.println("Rent for a day:"+rent);
        System.out.println("Number of seats:"+seat);
        System.out.println("Airconditioning:"+ac);
        //System.out.println("Rent for "+n+" days"+amount);
        if(ac){
            amount=(n*rent)+((n*rent)*0.1);
        }else{
            amount=(n*rent);
        }
        System.out.println("Rent for "+n+" days"+amount);
        System.out.println("---------------------------------------------------------------------------");
    }
}

public class Program4 {
    public static void main(String[] args) {
        //Vehicles v = new Vehicles();
        Vehicles v1 = new Vehicles("TN 31 AA 2026","AUDI",2000 );
        Car c = new Car();
        Car c2 = new Car("TN 31 AA 2026", "BMW", 3000, 4, true);
        Car c1 = new Car(v1,6,false);
        c.rent_car(5);
        c2.rent_car(10);
        c1.rent_car(4);
    }
}
