public class MusicPlayer {

    private boolean isOn;
    private int volume = 50;
    public boolean isOn() {
        return isOn;
    }

    public void turnOn() {

        isOn = true;

    }

    public void turnOff() {

        isOn = false;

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
}
