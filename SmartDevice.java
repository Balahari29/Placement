// . Abstract Class: SmartDevice
// o Fields: String deviceName
// o Constructor to set device name
// o Getter and Setter for deviceName
// o Abstract method: void performFunction()
abstract class SmartDevice{
    private String deviceName;
    SmartDevice(String deviceName){
        this.deviceName = deviceName;
    }
    public String getdeviceName(){
        return deviceName;
    }
    public void setdeviceName(String deviceName){
        this.deviceName = deviceName;
    }
    abstract void performFunction();

}