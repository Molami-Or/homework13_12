public final class SmartLock extends Device{
    private boolean locked = true;

    public SmartLock(String name) {
        super(name);
    }

    public void lock() {
        locked = true;
    }


    public void unlock() {
        locked = false;
    }

    @Override
    public void operate() {
        System.out.println("Current locked state = " + locked);
    }

    @Override
    public String toString() {
        return "SmartLock{" + super.toString() +
                "locked=" + locked +
                '}';
    }
}