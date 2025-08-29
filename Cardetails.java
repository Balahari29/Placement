abstract class Vehicle{
   private  String type;
    private String No;
    static int Vehiclecount = 0;
   //create getter and setter methods for type and No
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }
    public String getNo() {
        return No;
    }
    public void setNo(String No) {
        this.No = No;
    }
    Vehicle(String type, String No){
        this.type = type;
        this.No=No;
        Vehiclecount++;
    }
    abstract void start(); 

    
}
class Car extends Vehicle{
   private String model;
   private int year;
    //create getter and setter methods for model and year
    public String getModel() {
        return model;
    }
    public int getYear() {
        return year;
    }
   
    Car(String type, String No, String model, int year){
        super(type, No);
        this.model = model;
        this.year = year;
    }
    public void start() {
        System.out.println("Car is starting...");
    }

}
class Owner extends Car{
    String ownerName;
    long phoneNum;
    Owner(String type, String No, String model, int year, String ownerName, long phoneNum){
        super(type, No, model, year);
        this.ownerName = ownerName;
        this.phoneNum = phoneNum;
    }
    void display(){
        start();
        System.out.println("Vehicle Details:");
        System.out.println("Vehicle Type: " + getType());
        System.out.println("Vehicle Number: " + getNo());
        System.out.println("Model: " + getModel());
        System.out.println("Year: " + getYear());
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Phone Number: " + phoneNum);
        System.out.println("Total Vehicles: " + Vehiclecount);
    }

    }

public class Cardetails{
    public static void main(String[] args) {
        Owner owner = new Owner("Fourwheeler", "TN7207", "Toyota Camry", 2020, "Yorichi", 99361052234L);
        owner.display();
        System.out.println();
        owner.setType("Sedan");
        owner.setNo("TN7208");
        owner.display();
    

    }
}

