class Product{
    int id;
    String name;
    double price;

    public Product(String name,int id,double price) {
        this.id=id;
        this.name=name;
    }
    void finalprice(){
        System.out.println("Name:"+name);
        System.out.println("Id:"+id);
        System.out.println("Price:"+price);
    }
    
}
class ElectronicProduct extends Product{
    int warenty;
    String brand;

    public ElectronicProduct(String name,int id,double price,int warenty,String brand){
        super(name,id,price);
        this.warenty=warenty;
        this.brand=brand;
    }
    void finalprice(){
        System.out.println("Name:"+name);
        System.out.println("ID:"+id);
        System.out.println("Price:"+price+(price*0.18));
        System.out.println("Warenty"+warenty);
        System.out.println("brand"+brand);
    }
}

class Smartphone extends ElectronicProduct{
    int ram;
    int storage;
    int battery;

    public Smartphone(String name,int id,double price,int warenty,String brand,int ram,int storage,int battery) {
        super(name,id,price,warenty,brand);
        this.ram=ram;
        this.storage=storage;
        this.battery=battery;
    }
    void finalprice(){
        System.out.println("Name:"+name);
        System.out.println("ID:"+id);
        System.out.println("Price:"+price+(price*0.18));
        System.out.println("Warenty"+warenty);
        System.out.println("brand"+brand);
        System.out.println("ram"+ram);
        System.out.println("storage"+storage);
        System.out.println("battery"+battery);
    }
    
}
public class Program6 {
    public static  void main(String[] args){
        Smartphone s = new Smartphone("Galaxy 47", 1234, 270000, 2, "Samsung", 16, 128, 4000);
        s.finalprice();
    }
}
