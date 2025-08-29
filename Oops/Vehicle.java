public class Vehicle{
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
}