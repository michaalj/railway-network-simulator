package Projekt1.Carriages;

import java.util.Random;

public class BasicFreightCarriage extends Carriage {

    private int rustLevel;
    private int hasGraffiti;

    public BasicFreightCarriage() {
        super("Basic Freight", 1600, 6700);
        this.identificationNumber = "TP" + ++counter;
        loadCarriage();
    }

    public BasicFreightCarriage(String name, int netWeight, int grossWeight) {
        super(name, netWeight, grossWeight);
    }


    public void checkRustLevel() {
        Random generator = new Random();
        rustLevel = generator.nextInt(100);
        if (rustLevel >= 70) {
            System.out.println("Carriage is not fit for use!");
        } else if (rustLevel >= 40 && rustLevel < 70) {
            System.out.println("Carriage should be sent for maintenance");
        } else if (rustLevel < 40) {
            System.out.println("Carriage is fit for use.");
        }
    }

    public void checkForGraffiti() {
        hasGraffiti = (int) (Math.random() * 2) + 1;
        if (hasGraffiti == 1) {
            System.out.println("Carriage has no graffiti on exterior walls.");
        } else {
            System.out.println("Carriage has graffiti.");
        }
    }


    @Override
    public boolean isConnected() {
        return false;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
