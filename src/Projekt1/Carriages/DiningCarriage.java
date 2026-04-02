package Projekt1.Carriages;

import java.util.Scanner;

public class DiningCarriage extends Carriage {

    private final boolean airConditioned = true;


    private int carriageClass = (int) (Math.random() * 2) + 1;
    private String menu;

    public DiningCarriage() {
        super("Dining", 3500, 6000);
        this.identificationNumber = "RES" + ++counter;
        loadCarriage();
    }

    public boolean isConnected() {
        return true;
    }



    public String showMenu() {
        String menu = "1. Beverages: A: Mineral Water | B: Coca Cola | C: Fanta | D: Black Tea " +
                "| E: Espresso | F: Latte\n" +
                "2. Breakfast: G: Frankfurters | H: Scrambled Eggs | I: Potato Pancakes\n" +
                "3. Soups: J: Chicken Broth | K: Sour Rye Soup | L: Beetroot Soup\n" +
                "4. Dinner: M: Pork Cutlet | N: Pierogi, Bigos | O: Meatloaf\n " +
                "5. Dessert: P: Cheesecake | R: Chocolate Cake | S: Vanilla Ice Cream with Whipped Cream\n";
        return menu;
    }

    public void serveComplimentary() {
        if (carriageClass == 1) {
            System.out.println("The passenger receives a complimentary snack and still or sparkling mineral water.");
        } else {
            System.out.println("The passenger receives still or sparkling mineral water.");
        }
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
