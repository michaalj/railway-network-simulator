package Projekt1.Carriages;



public class ExplosiveMaterialsCarriage extends HeavyFreightCarriage {

    private boolean waterproof;
    private boolean fireSuppressionSystem;

    public ExplosiveMaterialsCarriage() {
        super("Explosive Materials", 2200, 8000);
        this.identificationNumber = "MW" + Integer.toString(++counter);
        loadCarriage();
    }

    public void checkFireSuppressionSystem() {
        if (Math.random() * 4 >= 0.5) {
            fireSuppressionSystem = false;
        } else {
            fireSuppressionSystem = true;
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
