public class Thermostat extends Device {
    private int targetTemperature = 22;

    public Thermostat(String name) {
        super(name);
    }

    public Thermostat setTargetTemperature(int value) {
        if (value >= 16 && value <= 30) this.targetTemperature = value;

        return this;
    }

    @Override
    public void operate() {
        System.out.println("target temperature = " + targetTemperature);
    }

    @Override
    public String toString() {
        return "Thermostat{ " + super.toString() +
                "targetTemperature=" + targetTemperature +
                '}';
    }
}