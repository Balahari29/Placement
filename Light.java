// Concrete Class: Light (extends SmartDevice)
// o Field: int brightnessLevel
// o Method: void setBrightness(int level)
// o Override performFunction() to show brightness change
class Light extends SmartDevice {
    private int brightnessLevel;
    
     Light(String deviceName) {
        super(deviceName);
        this.brightnessLevel = 0;
    }
    
    void setBrightness(int level) {
        this.brightnessLevel = level;
    }
        
    
    public int getBrightnessLevel() {
        return brightnessLevel;
    }
    
    @Override
    public void performFunction() {
        System.out.println( getdeviceName()+ " is now operating at " + brightnessLevel + "% brightness");
    }
}
