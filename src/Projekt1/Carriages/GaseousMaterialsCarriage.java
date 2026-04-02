package Projekt1.Carriages;

public class GaseousMaterialsCarriage extends BasicFreightCarriage {

    private boolean pressureRegulationSystem;
    private boolean insulationSystem;

    public GaseousMaterialsCarriage() {
        super("Gaseous Materials", 1600, 6700);
        this.identificationNumber = "MatG" + ++counter;
        loadCarriage();
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public boolean isConnected() {
        return false;
    }
}
