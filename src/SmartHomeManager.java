public class SmartHomeManager{


    private Device[] generateDevices() {
        Device[] devices = new Device[10];

        SmartLight livingRoomLight = new SmartLight("Living Room Light");
        livingRoomLight.setBrightness(80);
        livingRoomLight.setTemperature(4000);
        devices[0] = livingRoomLight;

        SmartLight kitchenLight = new SmartLight("Kitchen Light");
        kitchenLight.setBrightness(60);
        kitchenLight.setTemperature(5000);
        devices[1] = kitchenLight;

        RGBLight gamingRoomLight = new RGBLight("Gaming Room Light");
        gamingRoomLight.setBrightness(90);
        gamingRoomLight.setTemperature(3500);
        gamingRoomLight.setColor("Blue");
        devices[2] = gamingRoomLight;

        RGBLight bedroomLight = new RGBLight("Bedroom Light");
        bedroomLight.setBrightness(30);
        bedroomLight.setTemperature(2700);
        bedroomLight.setColor("Purple");
        devices[3] = bedroomLight;

        Thermostat livingRoomAC = new Thermostat("Living Room AC");
        livingRoomAC.setTargetTemperature(24);
        devices[4] = livingRoomAC;

        Thermostat bedroomAC = new Thermostat("Bedroom AC");
        bedroomAC.setTargetTemperature(20);
        devices[5] = bedroomAC;

        SecurityCamera entranceCamera = new SecurityCamera("Entrance Camera");
        entranceCamera.setNightVision(true);
        devices[6] = entranceCamera;

        SecurityCamera gardenCamera = new SecurityCamera("Garden Camera");
        gardenCamera.setNightVision(false);
        devices[7] = gardenCamera;

        SmartLock frontDoor = new SmartLock("Front Door");
        frontDoor.lock();
        devices[8] = frontDoor;

        SmartLock backDoor = new SmartLock("Back Door");
        backDoor.lock();
        devices[9] = backDoor;

        for (Device device : devices) {
            device.turnOff();
        }

        return devices;
    }

    public void printDevices(Device[] devices) {
        for (Device device : devices) {
            System.out.println(device.toString());
        }
    }

    public void operateActiveDevices(Device[] devices) {
        for (Device device : devices) {
            if (device.isPoweredOn()) device.operate();
        }
    }

    public int countActiveDevices(Device[] devices) {
        int count = 0;

        for (Device device : devices) {
            if (device.isPoweredOn()) count++;
        }

        return count;
    }
    public void turnOffAllDevices(Device[] devices) {
        for (Device device : devices) device.turnOff();
    }
    public void start() {
        Device[] devices = generateDevices();

        printDevices(devices);

        devices[0].turnOn();
        devices[2].turnOn();
        devices[4].turnOn();
        devices[6].turnOn();
        devices[9].turnOn();

        System.out.println(countActiveDevices(devices)); // needs to be 5

        operateActiveDevices(devices);

        devices[2].turnOff();

        System.out.println(countActiveDevices(devices)); // needs to be 4

        turnOffAllDevices(devices);

        System.out.println(countActiveDevices(devices));

        printDevices(devices);
    }
}