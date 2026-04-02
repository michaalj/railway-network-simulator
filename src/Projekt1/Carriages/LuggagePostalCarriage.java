package Projekt1.Carriages;

public class LuggagePostalCarriage extends Carriage {

    private int postalParcelCount;
    private String parcelType;

    public LuggagePostalCarriage() {
        super("Luggage Postal", 1700, 6100);
        this.identificationNumber = "BagPocz" + ++counter;
        loadCarriage();
    }


    @Override
    public boolean isConnected() {
        return false;
    }

}
