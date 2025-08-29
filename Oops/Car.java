public class Car extends Vehicle{
    String model;
    int year;
    Car(String type, String No, String model, int year){
        super(type, No);
        this.model = model;
        this.year = year;
    }
   
}