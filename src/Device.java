public abstract class Device {
    private static int nextId = 1000;
    private int id;
    private String name;
    private boolean poweredOn;

    public Device(String name) {
        this.name = name;
        this.id = nextId;
        Device.nextId++;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public final boolean isPoweredOn() {
        return this.poweredOn;
    }

    public final void turnOn() {
        this.poweredOn = true;
    }

    public final void turnOff() {
        this.poweredOn = false;
    }

    public abstract void operate();

    @Override
    public String toString() {
        return "Device{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", poweredOn=" + poweredOn +
                '}';
    }
}