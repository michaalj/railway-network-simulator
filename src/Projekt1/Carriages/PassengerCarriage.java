package Projekt1.Carriages;

import java.util.List;
import java.util.Map;

public class PassengerCarriage extends Carriage {

    private int passengerCount;
    private boolean airConditioned;

    public PassengerCarriage() {
        super("Passenger", 3500, 5500);
        this.identificationNumber = "PAS" + Integer.toString(++counter);
        loadCarriage();
    }

    public boolean isAirConditioned() {
        if ((int) (Math.random() * 7) < 6) {
            airConditioned = true;
        } else {
            airConditioned = false;
        }
        return airConditioned;
    }

    public void doorSound() {
        int a = (int) (Math.random() * 4) + 1;
        if (a == 1) {
            System.out.println("SZZZ");
        } else if (a == 2) {
            System.out.println("ZIIIIUP");
        } else if (a == 3) {
            System.out.println("TSSSSSS");
        } else {
            System.out.println("PFFFFF");
        }
    }

    @Override
    public void loadCarriage() {
        super.loadCarriage();
        passengerCount = cargo / 70;
    }


    @Override
    public boolean isConnected() {
        return true;
    }

    @Override
    public String toString() {
        return "\nCarriage [ " +
                toStringBaseCarriage() + ", passengerCount: " + passengerCount +
                "]";
    }

}
