public class SecurityCamera extends Device{
    private boolean nightVision = false;

    public SecurityCamera(String name) {
        super(name);
    }

    public void setNightVision(boolean enabled) {
        this.nightVision = enabled;
    }

    @Override
    public void operate() {
        System.out.println("Camera is Recording, is night Vision = " + nightVision);
    }

    @Override
    public String toString() {
        return "SecurityCamera{" + super.toString() +
                "nightVision=" + nightVision +
                '}';
    }
}