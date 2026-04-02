package Projekt1;

import Projekt1.Service.UserInterface;
import Projekt1.Station.ConnectionGraph;
import Projekt1.Station.Station;

public class Presentation {
    public static void main(String[] args) {
        UserInterface userInterface = new UserInterface();
        ConnectionGraph connectionGraph = userInterface.getConnectionGraph();

        Station stationA = connectionGraph.addStation("Warszawa Centralna");
        Station stationB = connectionGraph.addStation("Sopot Glowny");
        Station stationC = connectionGraph.addStation("Katowice");

        connectionGraph.addConnection(stationA, stationB, 100);
        connectionGraph.addConnection(stationA, stationC, 300);

        userInterface.addConnection();
        userInterface.generateLocomotives(2);
        userInterface.generateCarriages(14);
        userInterface.createNewTrainComposition();
        userInterface.addExistingCarriageToComposition();
        userInterface.addExistingCarriageToComposition();
        userInterface.addExistingLocomotiveToComposition();
        userInterface.startTrainJourney();
        userInterface.displayTrainCompositionInfo();
        userInterface.reloadCarriages();
        userInterface.triggerTrainBreakdown();
        userInterface.resolveTrainBreakdown();
        userInterface.removeLocomotiveFromComposition();
        userInterface.removeCarriageFromComposition();
        userInterface.removeTrainComposition();
        userInterface.removeLocomotive();
        userInterface.removeCarriage();
        userInterface.generateTrainCompositions(25, 100, 4);
        userInterface.startAllTrainJourneys();
        userInterface.menu();
    }
}
