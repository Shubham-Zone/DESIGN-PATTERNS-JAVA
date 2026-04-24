package FULL_REMOTE_CONTROL;

public class RemoteLoader {
    public static void main(String[] args) {
        RemoteControl remoteControl = new RemoteControl();

        // KitchenLight kitchedLight = new KitchenLight("Kitched");
        // GarageDoor garageDoor = new GarageDoor("Garage door");

        // LightOnCommand kitchedLightOn = new LightOnCommand(kitchedLight);
        // LightOffCommand kitchedLightOff = new LightOffCommand(kitchedLight);

        // GarageDoorOpenCommand garageDoorOpenCommand = new GarageDoorOpenCommand(garageDoor);
        // GarageDoorCloseCommand garageDoorCloseCommand = new GarageDoorCloseCommand(garageDoor);

        // remoteControl.setCommand(0, livingRoomLightOn, livingRoomLightOff);
        // remoteControl.setCommand(1, kitchedLightOn, kitchedLightOff);
        // remoteControl.setCommand(2, garageDoorOpenCommand, garageDoorCloseCommand);

        // System.out.println(remoteControl.toString());

        // remoteControl.onButtonWasPushed(0);
        // remoteControl.offButtonWasPushed(0);

        // remoteControl.onButtonWasPushed(1);
        // remoteControl.offButtonWasPushed(1);

        // remoteControl.onButtonWasPushed(2);
        // remoteControl.offButtonWasPushed(2);
    
        LivingRoomLight livingRoomLight = new LivingRoomLight("Living Room");

        LightOnCommand livingRoomLightOn = new LightOnCommand(livingRoomLight);
        LightOffCommand livingRoomLightOff = new LightOffCommand(livingRoomLight);

        remoteControl.setCommand(0, livingRoomLightOn, livingRoomLightOff);

        remoteControl.onButtonWasPushed(0);
        remoteControl.offButtonWasPushed(0);

        System.out.println(remoteControl.toString()); // undoCommand should be livingRoomLightOff
        remoteControl.undoButtonWasPushed(); // It will on the light

        remoteControl.offButtonWasPushed(0);
        remoteControl.onButtonWasPushed(0);
    
        System.out.println(remoteControl.toString()); // undoCommand should be livingRoomLightOn
        remoteControl.undoButtonWasPushed(); // It will off the light
    }
}
