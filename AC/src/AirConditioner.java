public class AirConditioner {

    private boolean isOn = false;
    private int tempratureOfAc = 16;


    public void isTurnedOn() {

        isOn = true;
    }

    public boolean isOn() {

        return isOn;

    }


    public void isTurnedOff() {

        isOn = false;

    }

    public void isIncreased() {

        tempratureOfAc++;

    }

    public int getTemperature() {

        return tempratureOfAc;

    }

    public void isReduced() {

        if (isOn && tempratureOfAc > 16) {

            tempratureOfAc--;
        }

    }


    public void increase() {

        if(isOn && tempratureOfAc < 30){

            tempratureOfAc++;

        }
    }

    public void decrease() {

        if(isOn && tempratureOfAc > 16){

            tempratureOfAc--;

        }
    }
}
