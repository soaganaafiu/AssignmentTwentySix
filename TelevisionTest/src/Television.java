
public class Television {

    private boolean isOn = false;
    private int volume = 50;
    private int channel = 1;

    public void turnOn() {

        isOn = true;
    }

    public void turnOff() {

        isOn = false;
    }

    public boolean isOn() {

        return isOn;
    }

    public int getVolume() {

        return volume;
    }

    public void increaseVolume() {

        if (isOn && volume < 100) {
            volume++;
        }
    }

    public void decreaseVolume() {

        if (isOn && volume > 0) {
            volume--;
        }
    }

    public int getChannel() {

        return channel;
    }


}
