public class Bike {
    private boolean power;
    private int gear;
    private int speed;

    public Bike(boolean power, int gear, int speed) {
        this.power = power;
        this.gear = gear;
        this.speed = speed;
    }

    public void powerOn() {
        if (power == false) {
            this.power = true;
        }
    }
    public void powerOff() {
        if (power == true) {
            this.power = false;
        }
    }

    public boolean powerStatus() {
        return power;
    }

    public void changeGear() {
            if(power && gear == 0 ){
               gear++;
            }
    }


    public int getGear(){
        return gear;
    }

    public void accelerate(){

        if(gear == 2){
            speed+=2;
        }
        else if(gear == 1){
            speed++;

        }
        if (speed == 10){
            gear++;
        } else if (speed >= 20) {
            gear = 3;
        }

    }

    public int speedometer(){
        return speed;
    }
}

