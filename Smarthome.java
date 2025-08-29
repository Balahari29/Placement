// Create a House object with two rooms:
// ▪ Living Room (Light + Thermostat)
// ▪ Bedroom (Light + Thermostat)
// o Call methods to show all devices and perform functions
class Smarthome{
   public static void main(String[] args) {
     Light light1 = new Light("Living Room Light");
     Thermostat thermostat1 = new Thermostat("Living Room Thermostat",20.0);
      
     
     light1.setBrightness(75);
     thermostat1.setTemperature(22.5);
     Room livingRoom = new Room("Living Room", light1, thermostat1);
     Light light2 = new Light("Bedroom Light");
     Thermostat thermostat2 = new Thermostat("Bedroom Thermostat",20.0);
    light2.setBrightness(30);
    
       
       Room bedroom = new Room("Bedroom", light2, thermostat2);

       House house = new House(livingRoom, bedroom);
       house.showAllDevices();
       house.controlAllDevices();
}
}