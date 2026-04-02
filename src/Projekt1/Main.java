package Projekt1;

import Projekt1.Service.UserInterface;

public class Main {
    public static void main(String[] args) {

        UserInterface userInterface = new UserInterface();
        userInterface.generateTrainCompositions(25, 100, 4);
        userInterface.startAllTrainJourneys();
        userInterface.menu();
    }
}
