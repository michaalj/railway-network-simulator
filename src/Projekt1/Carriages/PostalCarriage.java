package Projekt1.Carriages;

public class PostalCarriage extends Carriage {


    private String deliveryCompany;
    private String senderCompany;

    public PostalCarriage() {
        super("Postal", 3200, 4800);
        this.identificationNumber = "POCZ" + ++counter;
        loadCarriage();
    }

    public void sortLetters() {
        int a = (int) (Math.random() * (1842 - 1838) + 1838);
        if (a == 1841)
            System.out.println("Letters were not sorted in carriages");
        else
            System.out.println("Letters were sorted in carriages");
    }


    @Override
    public boolean isConnected() {
        return true;
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
