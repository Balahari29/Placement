// Concrete Class: Thermostat (extends SmartDevice)
// o Field: double temperature
// o Method: void setTemperature(double temp)
// o Override performFunction() to show temperature set
class Thermostat extends SmartDevice {
    private double temperature;
    
    public Thermostat(String name, double temperature) {
        super(name);
        this.temperature = temperature;
    }
    public void setTemperature(double temp) {
        this.temperature = temp;
        performFunction();
    }
    @Override
    public void performFunction() {
        System.out.println("Thermostat set to " + temperature + " degrees");
    }
}