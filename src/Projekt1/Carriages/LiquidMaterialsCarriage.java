package Projekt1.Carriages;


import java.util.Random;

public class LiquidMaterialsCarriage extends BasicFreightCarriage {
    Random random = new Random();
    private boolean waterproof;
    private int requiredTemperature;

    public LiquidMaterialsCarriage() {
        super("Liquid Materials", 1600, 6700);
        this.identificationNumber = "MatC" + ++counter;
        loadCarriage();
    }

    public LiquidMaterialsCarriage(String name, int netWeight, int grossWeight) {
        super(name, netWeight, grossWeight);
    }

    public void checkWaterproofing() {
        waterproof = random.nextBoolean();
        if (waterproof) {
            System.out.println("Carriage is not leaking");
        } else {
            System.out.println("Carriage is leaking.");
        }
    }

    public void checkTransportTemperature() {
        requiredTemperature = random.nextInt(50);
        if (requiredTemperature > 35) {
            System.out.println("Improper temperature for transporting goods");
        } else if (15 < requiredTemperature && requiredTemperature <= 35) {
            System.out.println("Only certain goods can be transported.");
        } else {
            System.out.println("Everything is in order");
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
