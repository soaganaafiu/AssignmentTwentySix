
public class Bike {

    private boolean isOn;
    private int speed;
    private int gear = 1;

    public boolean turnedOn() {
        return isOn;
    }

    public void turnOn() {
        isOn = true;
    }

    public void turnOff() {
        isOn = false;
    }

    public void accelerate() {

        if (isOn) {
            speed += gear;

            if (speed <= 20) {
                gear = 1;
            } else if (speed <= 30) {
                gear = 2;
            } else if (speed <= 40) {
                gear = 3;
            } else {
                gear = 4;
            }
        }
    }

    public int getSpeed() {
        return speed;
    }

    public int getGear() {
        return gear;
    }
}
