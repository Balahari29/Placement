// . Class: Room
// o Fields: String roomName, SmartDevice device1, SmartDevice device2
// o Constructor to initialize all fields
// o Method: void showRoomDevices() → print the room and its devices
// o Method: void controlDevices() → call performFunction() for each device
class Room{
     private String roomName;
     private SmartDevice device1;
     private SmartDevice device2;
     Room(String roomName, SmartDevice device1, SmartDevice device2){
            this.roomName = roomName;
            this.device1 = device1;
            this.device2 = device2;
}


void showRoomDevices(){
    System.out.println("Room Name: " + roomName);
    System.out.println("Device:"+device1.getdeviceName());
    System.out.println("Device:"+device2.getdeviceName());

    
}

void controlDevices(){
    device1.performFunction();
    device2.performFunction();
}
}

// . Class: SmartDevice
