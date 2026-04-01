package q1;


public class Device implements SmartDevice {

    public void turnOn() { }

    public void turnOff() { }

    public void playMusic() {
        throw new UnsupportedOperationException();
    }

    public void setTemperature(int temperature) {
        throw new UnsupportedOperationException();
    }
}
