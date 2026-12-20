public class RGBLight extends SmartLight {
    public String color = "White";

    public RGBLight(String name) {
        super(name);
    }

    public RGBLight setColor(String color) {
        this.color = color;

        return this;
    }

    @Override
    public void operate() {
        super.operate();
        System.out.println("color = " + color);
    }

    @Override
    public String toString() {
        return "RGBLight { " + super.toString() + "color= " + color +
                '}';
    }
}