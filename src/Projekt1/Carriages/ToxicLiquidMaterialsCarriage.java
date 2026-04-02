package Projekt1.Carriages;

import Projekt1.Interface.HeavyFreightCarriageFeatures;

public class ToxicLiquidMaterialsCarriage extends LiquidMaterialsCarriage implements HeavyFreightCarriageFeatures {

    private int tankCapacity;
    private String hazardLabel;

    private String brakeNoise;

    public ToxicLiquidMaterialsCarriage() {
        super("Toxic Liquid Materials", 2200, 8000);
        this.identificationNumber = "MatCT" + ++counter;
        loadCarriage();
    }

    @Override
    public boolean isConnected() {
        return false;
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public void brakeSound() {
        int a = (int) (Math.random() * 4);
        if (a == 1) {
            brakeNoise = "IIIIIIIIIIIIIII";
            System.out.println(brakeNoise);
        } else if (a == 2) {
            brakeNoise = "IIIIIIIIIIIIIIIIIIIIIIIII";
            System.out.println(brakeNoise);
        } else {
            brakeNoise = "IIIIIIIIIIIIII";
            System.out.println(brakeNoise);
        }
    }

    @Override
    public void secureCargo() {
        if (chains && handles && straps && wedges) {
            System.out.println("Safety measures ready! Carriage is prepared for departure");
        } else {
            System.out.println("Carriage is not secured! Please check safety measures!");
        }
    }
}
