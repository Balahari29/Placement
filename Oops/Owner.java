public class Owner extends Car{
    String ownerName;
    long phoneNum;
    Owner(String type, String No, String model, int year, String ownerName, long phoneNum){
        super(type, No, model, year);
        this.ownerName = ownerName;
        this.phoneNum = phoneNum;
    }
    void display(){
        System.out.println("Vehicle Type: " + getType());
        System.out.println("Vehicle Number: " + getNo());
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Phone Number: " + phoneNum);
        System.out.println("Total Vehicles: " + Vehiclecount);
    }

    }