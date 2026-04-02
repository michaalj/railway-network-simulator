package Projekt1.Carriages;

import java.util.Objects;
import java.util.Random;

public class Locomotive {

    private static final Random random = new Random();
    private String identificationNumber;
    private static int counter;
    private int maxCarriages = 15;
    private int maxTowingCapacity = 60000;
    private int maxElectricalGridCarriages = 9;
    private boolean canOperate = true;

    public Locomotive() {
        this.identificationNumber = "L" + ++counter;
    }

    public Locomotive(int maxCarriages, int maxTowingCapacity, int maxElectricalGridCarriages) {
        this();
        this.maxCarriages = maxCarriages;
        this.maxTowingCapacity = maxTowingCapacity;
        this.maxElectricalGridCarriages = maxElectricalGridCarriages;
    }


    public String getIdentificationNumber() {
        return identificationNumber;
    }

    public void setIdentificationNumber(String identificationNumber) {
        this.identificationNumber = identificationNumber;
    }

    public int getMaxCarriages() {
        return maxCarriages;
    }

    public int getMaxTowingCapacity() {
        return maxTowingCapacity;
    }

    public int getMaxElectricalGridCarriages() {
        return maxElectricalGridCarriages;
    }

    public boolean canOperate() {
        return canOperate;
    }

    public void setCanOperate(boolean canOperate) {
        this.canOperate = canOperate;
    }

    public void setMaxCarriages(int maxCarriages) {
        this.maxCarriages = maxCarriages;
    }

    public void setMaxTowingCapacity(int maxTowingCapacity) {
        this.maxTowingCapacity = maxTowingCapacity;
    }

    public void setMaxElectricalGridCarriages(int maxElectricalGridCarriages) {
        this.maxElectricalGridCarriages = maxElectricalGridCarriages;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Locomotive)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        Locomotive otherLocomotive = (Locomotive) obj;
        return (otherLocomotive.getIdentificationNumber().equals(this.getIdentificationNumber()));
    }

    @Override
    public int hashCode() {
        return Objects.hash(identificationNumber);
    }

    @Override
    public String toString() {
        return "\nLocomotive [ " +
                " ID: " + identificationNumber +
                ", maxCarriages: " + maxCarriages +
                ", maxTowingCapacity: " + maxTowingCapacity +
                ", maxElectricalGridCarriages: " + maxElectricalGridCarriages + "]";
    }
}
