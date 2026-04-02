package Projekt1.Carriages;

import Projekt1.Interface.LocomotiveElectricalGrid;

import java.util.Objects;

public abstract class Carriage implements LocomotiveElectricalGrid {

    protected String name;
    protected String sender;
    protected boolean secured = true;
    protected int netWeight;
    protected int maxGrossWeight;
    protected int cargo;
    protected String identificationNumber;
    protected static int counter = 0;


    public Carriage(String name, int netWeight, int maxGrossWeight) {
        this.name = name;
        this.netWeight = netWeight;
        this.maxGrossWeight = maxGrossWeight;
        this.sender = "PKP";
        loadCarriage();
    }

    public String getName() {
        return name;
    }

    public String getSender() {
        return sender;
    }

    public boolean isSecured() {
        return secured;
    }

    public int getNetWeight() {
        return netWeight;
    }

    public int getGrossWeight() {
        return maxGrossWeight;
    }

    public int getCargo() {
        return cargo;
    }

    public String getIdentificationNumber() {
        return identificationNumber;
    }

    public static int getCounter() {
        return counter;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public void setSecured(boolean secured) {
        this.secured = secured;
    }

    public void setNetWeight(int netWeight) {
        this.netWeight = netWeight;
    }

    public void setGrossWeight(int grossWeight) {
        this.maxGrossWeight = grossWeight;
    }

    public void setCargo(int cargo) {
        this.cargo = cargo;
    }

    public void setIdentificationNumber(String identificationNumber) {
        this.identificationNumber = identificationNumber;
    }

    public static void setCounter(int counter) {
        Carriage.counter = counter;
    }

    public void loadCarriage() {
        int maxCargoWeight = getGrossWeight() - getNetWeight();
        if (maxCargoWeight > 0) {
            cargo = (int) (Math.random() * maxCargoWeight);
        }
    }

    public int getWeight() {
        return getNetWeight() + cargo;
    }


    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Carriage)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        return (((Carriage) obj).getIdentificationNumber().equals(this.getIdentificationNumber()));
    }

    @Override
    public int hashCode() {
        return Objects.hash(identificationNumber);
    }

    public String toStringBaseCarriage() {
        return " identificationNumber: " + identificationNumber +
                ", name: " + name +
                ", sender: " + sender +
                ", secured: " + secured +
                ", netWeight: " + netWeight +
                ", cargo: " + cargo +
                ", grossWeight: " + Integer.toString(netWeight + cargo);
    }

    @Override
    public String toString() {
        return "\nCarriage [ " +
                toStringBaseCarriage() +
                "]";
    }
}
