package Projekt1.Carriages;

import java.util.Random;

public class HeavyFreightCarriage extends Carriage {
    Random random = new Random();
    private String brakeNoise;
    private boolean handles = random.nextBoolean();
    private boolean wedges = random.nextBoolean();
    private boolean straps = random.nextBoolean();
    private boolean chains = random.nextBoolean();

    public HeavyFreightCarriage() {
        super("Heavy Freight", 2200, 8000);
        this.identificationNumber = "TC" + ++counter;
        loadCarriage();

    }

    public HeavyFreightCarriage(String name, int netWeight, int grossWeight) {
        super(name, netWeight, grossWeight);
    }

    public void brakeSound() {
        int a = (int) (Math.random() * 4);
        if (a == 1) {
            brakeNoise = "IIIIIIIIIIIIIII";
            System.out.println(brakeNoise);
        } else if (a == 2) {
            brakeNoise = "IIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIIII";
            System.out.println(brakeNoise);
        } else {
            brakeNoise = "IIIIIIIIIIIIIIIIIIIIIII";
            System.out.println(brakeNoise);
        }
    }

    public void secureCargo() {
        if (chains && handles && straps && wedges) {
            System.out.println("Safety measures ready! Carriage is prepared for departure");
        } else {
            System.out.println("Carriage is not secured! Please check safety measures!");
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
