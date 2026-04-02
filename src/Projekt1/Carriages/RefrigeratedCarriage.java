package Projekt1.Carriages;

public class RefrigeratedCarriage extends BasicFreightCarriage {

    private int requiredTemperature;
    private boolean thermalInsulation;

    public RefrigeratedCarriage() {
        super("Refrigerated", 1600, 6700);
        this.identificationNumber = "CH" + ++counter;
        loadCarriage();
    }

    @Override
    public boolean isConnected() {
        return true;
    }
}
