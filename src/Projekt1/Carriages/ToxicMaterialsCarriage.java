package Projekt1.Carriages;


public class ToxicMaterialsCarriage extends HeavyFreightCarriage {

    private String toxicMaterialName;
    private boolean specialVentilationSystem;

    public ToxicMaterialsCarriage() {
        super("Toxic Materials", 2200, 8000);
        this.identificationNumber = "MatT" + ++counter;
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
}
