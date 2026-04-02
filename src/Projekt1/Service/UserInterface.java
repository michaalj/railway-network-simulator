package Projekt1.Service;

import Projekt1.Exceptions.*;
import Projekt1.Composition.TrainComposition;
import Projekt1.Station.ConnectionGraph;
import Projekt1.Station.Station;
import Projekt1.Station.Route;
import Projekt1.Carriages.*;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class UserInterface {

    private Vector<Carriage> unattachedCarriages;
    private Vector<Locomotive> unattachedLocomotives;
    private Vector<TrainComposition> trains;
    private ConnectionGraph connectionGraph;
    private Map<String, Thread> journeyThreadMap;

    public UserInterface() {
        this.unattachedCarriages = new Vector<>();
        this.unattachedLocomotives = new Vector<>();
        this.trains = new Vector<>();
        this.connectionGraph = new ConnectionGraph();
        this.journeyThreadMap = new ConcurrentHashMap<>();
    }

    public String info() {
        return "Please select an option from the menu: \n" +
                "0 - exit program\n" +
                "1 - create locomotive\n" +
                "2 - create carriage\n" +
                "3 - remove locomotive\n" +
                "4 - remove carriage\n" +
                "5 - add station\n" +
                "6 - add connection between stations\n" +
                "7 - generate locomotives\n" +
                "8 - generate carriages\n" +
                "9 - generate stations\n" +
                "10 - generate connections\n" +
                "11 - generate train compositions\n" +
                "12 - display locomotives\n" +
                "13 - display carriages\n" +
                "14 - train composition menu\n" +
                "? - display menu\n";
    }

    public void menu() {
        System.out.println(info());
        FileWriter fileWriter = new FileWriter(trains);
        Thread fileWriterThread = new Thread(fileWriter);
        fileWriterThread.start();
        Scanner sc = new Scanner(System.in);
        String menuOption = sc.nextLine();
        mainLoop:
        while (menuOption != "0") {
            switch (menuOption) {
                case "0":
                    System.out.println("Exiting program");
                    fileWriter.setCanWriteToFile(false);
                    stopAllTrains();
                    break mainLoop;
                case "1":
                    generateLocomotives(1);
                    System.out.println("Created 1 locomotive");
                    break;
                case "2":
                    generateCarriages(1);
                    System.out.println("Created 1 carriage");
                    break;
                case "3":
                    removeLocomotive();
                    break;
                case "4":
                    removeCarriage();
                    break;
                case "5":
                    addStation();
                    break;
                case "6":
                    addConnection();
                    break;
                case "7":
                    System.out.println("How many locomotives do you want to generate?");
                    generateLocomotives(sc.nextInt());
                    sc.nextLine();
                    break;
                case "8":
                    System.out.println("How many carriages do you want to generate?");
                    generateCarriages(sc.nextInt());
                    sc.nextLine();
                    break;
                case "9":
                    System.out.println("How many stations do you want to generate?");
                    generateStations(sc.nextInt());
                    sc.nextLine();
                    break;
                case "10":
                    System.out.println("How many bidirectional connections per station do you want to generate?");
                    generateConnections(sc.nextInt());
                    sc.nextLine();
                    break;
                case "11":
                    System.out.println("How many trains do you want to generate?");
                    generateTrainCompositions(sc.nextInt(), 10, 2);
                    sc.nextLine();
                    break;
                case "12":
                    displayLocomotives();
                    break;
                case "13":
                    displayCarriages();
                    break;
                case "14":
                    trainCompositionMenu();
                    break;
                case "?":
                    System.out.println(info());
                    break;
                default:
                    System.out.println("Command not recognized, type ? to display menu.");
            }
            menuOption = sc.nextLine();
        }
    }

    public void trainCompositionMenu() {
        System.out.println(trainCompositionMenuInfo());
        Scanner scanner = new Scanner(System.in);
        String menuOption = scanner.nextLine();
        compositionMenu:
        while (menuOption != "0s") {
            switch (menuOption) {
                case "1":
                    addExistingLocomotiveToComposition();
                    break;
                case "2":
                    addExistingCarriageToComposition();
                    break;
                case "3":
                    triggerTrainBreakdown();
                    break;
                case "4":
                    startTrainJourney();
                    break;
                case "5":
                    createNewTrainComposition();
                    break;
                case "6":
                    startAllTrainJourneys();
                    break;
                case "7":
                    displayTrainCompositionInfo();
                    break;
                case "8":
                    stopAllTrains();
                    break;
                case "9":
                    reloadCarriages();
                    break;
                case "10":
                    removeLocomotiveFromComposition();
                    break;
                case "11":
                    removeCarriageFromComposition();
                    break;
                case "12":
                    removeTrainComposition();
                    break;
                case "13":
                    resolveTrainBreakdown();
                    break;
                case "?s":
                    System.out.println(trainCompositionMenuInfo());
                    break;
                case "0s":
                    break compositionMenu;
                default:
                    System.out.println("Command not recognized, type ?s to display menu.");
            }
            menuOption = scanner.nextLine();
        }
    }

    public String trainCompositionMenuInfo() {
        return "1 - add available locomotive\n" +
                "2 - add available carriage\n" +
                "3 - trigger/resolve train breakdown\n" +
                "4 - start train journey\n" +
                "5 - create new train composition\n" +
                "6 - start all train journeys\n" +
                "7 - display train composition info\n" +
                "8 - stop all trains\n" +
                "9 - reload carriages\n" +
                "10 - remove locomotive from train\n" +
                "11 - remove carriage from train\n" +
                "12 - remove train\n" +
                "0s - exit train composition menu\n" +
                "?s - display train composition menu";
    }

    public void generateStations(int count) {
        for (int i = 0; i < count; i++) {
            connectionGraph.addStation(String.valueOf(new Station("Station" + i)));
        }
    }

    public void generateConnections(int connectionsPerStation) {
        Set<Station> sourceStations = connectionGraph.getStations();
        for (Station sourceStation : sourceStations) {
            List<Station> destinationStations = new ArrayList<Station>();
            destinationStations.addAll(connectionGraph.getStations().stream().toList());
            destinationStations.remove(sourceStation);
            for (int i = 0; i < connectionsPerStation; i++) {
                Station destinationStation = destinationStations.get((int) (Math.random() * destinationStations.size()));
                int distance = (int) (Math.random() * 800) + 200;
                connectionGraph.addConnection(sourceStation, destinationStation, distance);
            }
        }
    }

    public void generateLocomotives(int count) {
        for (int i = 0; i < count; i++) {
            unattachedLocomotives.add(new Locomotive((int) ((Math.random() * 15) + 5), (int) ((Math.random() * 40000) + 50000), (int) ((Math.random() * 5) + 5)));
        }
    }

    public void generateCarriages(int count) {
        for (int i = 0; i < count; i++) {
            int type = (int) (Math.random() * 12) + 1;
            Carriage newCarriage;
            switch (type) {
                case 1:
                    newCarriage = new LuggagePostalCarriage();
                    break;
                case 2:
                    newCarriage = new RefrigeratedCarriage();
                    break;
                case 3:
                    newCarriage = new LiquidMaterialsCarriage();
                    break;
                case 4:
                    newCarriage = new ToxicLiquidMaterialsCarriage();
                    break;
                case 5:
                    newCarriage = new GaseousMaterialsCarriage();
                    break;
                case 6:
                    newCarriage = new ToxicMaterialsCarriage();
                    break;
                case 7:
                    newCarriage = new ExplosiveMaterialsCarriage();
                    break;
                case 8:
                    newCarriage = new PassengerCarriage();
                    break;
                case 9:
                    newCarriage = new PostalCarriage();
                    break;
                case 10:
                    newCarriage = new DiningCarriage();
                    break;
                case 11:
                    newCarriage = new HeavyFreightCarriage();
                    break;
                case 12:
                    newCarriage = new BasicFreightCarriage();
                    break;
                default:
                    newCarriage = new PassengerCarriage();
                    break;
            }
            unattachedCarriages.add(newCarriage);
        }
    }

    public void displayLocomotives() {
        System.out.println(unattachedLocomotives.toString());
    }

    public void displayCarriages() {
        System.out.println(unattachedCarriages.toString());
    }


    public void addStation() {
        System.out.println("Enter the name of the station to generate.");
        Scanner sc = new Scanner(System.in);
        connectionGraph.addStation(sc.nextLine());
    }

    public void addConnection() {
        System.out.println("Current schedule: \n" + connectionGraph.toString());
        System.out.println("Enter the name of the first station. ");
        Scanner sc = new Scanner(System.in);
        Station stationA = new Station(sc.nextLine());
        System.out.println("Enter the name of the second station. ");
        Station stationB = new Station(sc.nextLine());
        if (connectionGraph.containsStation(stationA) && connectionGraph.containsStation(stationB)) {
            System.out.println("Enter the distance between stations. ");
            connectionGraph.addConnection(stationA, stationB, sc.nextInt());
            System.out.println("Modified schedule: \n" + connectionGraph.toString());
        } else {
            System.out.println("The specified stations do not exist in the schedule");
        }
    }

    public void searchRoute() {
        System.out.println("Current schedule: \n" + connectionGraph.toString());
        System.out.println("Enter the name of the starting station. ");
        Scanner sc = new Scanner(System.in);
        Station stationA = new Station(sc.nextLine());
        System.out.println("Enter the name of the second station. ");
        Station stationB = new Station(sc.nextLine());
        Route route = connectionGraph.findRoute(stationA, stationB);
        if (route != null) {
            System.out.println(route);
        }
    }

    public void reloadCarriages() {
        TrainComposition selectedComposition = selectTrainComposition(trains, "Which composition do you want to reload. ");
        if (selectedComposition != null) {
            selectedComposition.reloadCarriages();
        }
    }

    public void removeLocomotive() {
        System.out.println("Unattached locomotives:\n " + unattachedLocomotives.toString());
        System.out.println("Enter locomotive ID to remove: ");
        Scanner scanner = new Scanner(System.in);
        String locomotiveId = scanner.nextLine();
        Locomotive locomotiveToRemove = null;
        for (Locomotive locomotive : unattachedLocomotives) {
            if (locomotiveId.equals(locomotive.getIdentificationNumber())) {
                locomotiveToRemove = locomotive;
            }
        }
        if (locomotiveToRemove != null) {
            unattachedLocomotives.remove(locomotiveToRemove);
        }
    }

    public void removeCarriage() {
        System.out.println("Unattached carriages:\n " + unattachedCarriages.toString());
        System.out.println("Enter carriage ID to remove: ");
        Scanner scanner = new Scanner(System.in);
        String carriageId = scanner.nextLine();
        Carriage carriageToRemove = null;
        for (Carriage carriage : unattachedCarriages) {
            if (carriageId.equals(carriage.getIdentificationNumber())) {
                carriageToRemove = carriage;

            }
        }
        if (carriageToRemove != null) {
            unattachedCarriages.remove(carriageToRemove);
        }
    }


    public void removeTrainComposition() {
        TrainComposition selectedComposition = selectTrainComposition(trains, "Which composition do you want to remove. ");
        if (selectedComposition != null) {
            selectedComposition.setCanOperate(false);
            Thread trainThread = journeyThreadMap.get(selectedComposition.getTrainId());
            while (trainThread != null && trainThread.isAlive()) {
                try {
                    Thread.sleep(1000);
                    System.out.println(selectedComposition.getTrainId() + " : " + "Waiting for train to stop.");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            if (trainThread == null || !trainThread.isAlive()) {
                selectedComposition.releaseConnection();
                for (Carriage carriage : selectedComposition.getCarriages()) {
                    unattachedCarriages.add(carriage);
                }
                selectedComposition.getCarriages().clear();
                for (Locomotive locomotive : selectedComposition.getLocomotives()) {
                    unattachedLocomotives.add(locomotive);
                }
                selectedComposition.getLocomotives().clear();
                trains.remove(selectedComposition);
                journeyThreadMap.remove(selectedComposition.getTrainId());
            }
        }
    }

    public void addExistingLocomotiveToComposition() {
        TrainComposition selectedComposition = selectTrainComposition(trains, "Enter train ID to attach locomotive to. ");
        if (selectedComposition != null) {
            System.out.println("Available locomotives: \n" + unattachedLocomotives.toString());
            System.out.println("Select locomotive ID to attach to train composition. ");
            Scanner scanner = new Scanner(System.in);
            String locomotiveId = scanner.nextLine();
            Locomotive locomotiveToRemoveFromUnattached = null;
            for (Locomotive locomotive : unattachedLocomotives) {
                if (locomotiveId.equals(locomotive.getIdentificationNumber())) {
                    try {
                        selectedComposition.addLocomotive(locomotive);
                        locomotiveToRemoveFromUnattached = locomotive;

                    } catch (LocomotiveAdditionException e) {
                        System.out.println(selectedComposition.getTrainId() + " : " + e.getMessage());
                    }
                }
            }
            if (locomotiveToRemoveFromUnattached != null) {
                unattachedLocomotives.remove(locomotiveToRemoveFromUnattached);
            }
        }
    }

    public void removeLocomotiveFromComposition() {
        TrainComposition selectedComposition = selectTrainComposition(trains, "Enter train ID to remove locomotive from. ");
        if (selectedComposition != null) {
            System.out.println("Attached locomotives: \n" + selectedComposition.getLocomotives());
            System.out.println("Select locomotive ID to remove from train composition. ");
            Scanner scanner = new Scanner(System.in);
            String locomotiveId = scanner.nextLine();
            Locomotive locomotiveToRemove = null;
            for (Locomotive locomotive : selectedComposition.getLocomotives()) {
                if (locomotiveId.equals(locomotive.getIdentificationNumber())) {
                    locomotiveToRemove = locomotive;
                }
            }
            if (locomotiveToRemove != null) {
                try {
                    selectedComposition.removeLocomotive(locomotiveToRemove, false);
                    unattachedLocomotives.add(locomotiveToRemove);
                } catch (LocomotiveRemovalException ex) {
                    System.out.println(selectedComposition.getTrainId() + " : " + ex.getMessage());
                }
            }
        }
    }

    public void removeCarriageFromComposition() {
        TrainComposition selectedComposition = selectTrainComposition(trains, "Enter train ID to remove carriage from. ");
        if (selectedComposition != null) {
            System.out.println("Attached carriages: \n" + selectedComposition.getCarriages());
            System.out.println("Select carriage ID to remove from train composition. ");
            Scanner scanner = new Scanner(System.in);
            String carriageId = scanner.nextLine();
            Carriage carriageToRemove = null;
            for (Carriage carriage : selectedComposition.getCarriages()) {
                if (carriageId.equals(carriage.getIdentificationNumber())) {
                    carriageToRemove = carriage;
                }
            }
            if (carriageToRemove != null) {
                try {
                    selectedComposition.removeCarriage(carriageToRemove);
                    unattachedCarriages.add(carriageToRemove);
                } catch (CarriageRemovalException ex) {
                    System.out.println(selectedComposition.getTrainId() + " : " + ex.getMessage());
                }
            }
        }
    }

    public void addExistingCarriageToComposition() {
        Scanner scanner = new Scanner(System.in);
        TrainComposition selectedComposition = selectTrainComposition(trains, "Enter train ID to attach carriage to. ");
        if (selectedComposition != null) {
            System.out.println("Available carriages: \n" + unattachedCarriages.toString());
            System.out.println("Select carriage ID to attach to train composition. ");
            String carriageId = scanner.nextLine();
            Carriage carriageToRemove = null;
            for (Carriage carriage : unattachedCarriages) {
                if (carriageId.equals(carriage.getIdentificationNumber())) {
                    try {
                        selectedComposition.addCarriage(carriage);
                        carriageToRemove = carriage;
                    } catch (ExcessiveCarriageCountException e) {
                        System.out.println(selectedComposition.getTrainId() + " : " + e.getMessage());
                    } catch (ExcessiveCarriageWeightException e) {
                        System.out.println(selectedComposition.getTrainId() + " : " + e.getMessage());
                    }
                }
            }
            if (carriageToRemove != null) {
                unattachedCarriages.remove(carriageToRemove);
            }
        }
    }

    public void stopAllTrains() {
        for (TrainComposition train : trains) {
            train.setCanOperate(false);
        }
    }

    public void displayTrainCompositionInfo() {
        TrainComposition selectedTrain = selectTrainComposition(trains, "Enter train ID to display. ");
        if (selectedTrain != null) {
            System.out.println(selectedTrain.toString());
        }
    }

    public void triggerTrainBreakdown() {
        Vector<TrainComposition> operationalTrains = trains.stream().filter(train -> train.canOperate()).collect(Collectors.toCollection(Vector::new));
        TrainComposition trainToModify = selectTrainComposition(operationalTrains, "Enter train ID to trigger breakdown on.");
        if (trainToModify != null) {
            trainToModify.setCanOperate(false);
        }
    }

    public void resolveTrainBreakdown() {
        Vector<TrainComposition> brokenTrains = trains.stream().filter(train -> !train.canOperate()).collect(Collectors.toCollection(Vector::new));
        TrainComposition trainToModify = selectTrainComposition(brokenTrains, "Enter train ID to resolve breakdown on.");
        if (trainToModify != null) {
            trainToModify.setCanOperate(true);
            Thread trainThread = journeyThreadMap.get(trainToModify.getTrainId());
            if (trainThread != null && !trainThread.isAlive()) {
                Thread newTrainThread = new Thread(trainToModify);
                journeyThreadMap.put(trainToModify.getTrainId(), newTrainThread);
                newTrainThread.start();
            }
        }
    }

    public void startTrainJourney() {
        TrainComposition trainToStart = selectTrainComposition(trains, "Enter train ID to start. ");
        if (trainToStart != null) {
            startSingleTrainJourney(trainToStart);
        }
    }

    public void startAllTrainJourneys() {
        for (TrainComposition train : trains) {
            startSingleTrainJourney(train);
        }
    }

    public void startSingleTrainJourney(TrainComposition trainToStart) {
        if (trainToStart != null && trainToStart.canOperate()) {
            try {
                trainToStart.calculateRoute();
                Thread trainThread = journeyThreadMap.get(trainToStart.getTrainId());
                if (trainThread == null) {
                    trainThread = new Thread(trainToStart);
                    journeyThreadMap.put(trainToStart.getTrainId(), trainThread);
                    trainThread.start();
                    System.out.println(trainToStart.getTrainId() + ": train started its journey.");
                } else if (!trainThread.isAlive()) {
                    Thread newTrainThread = new Thread(trainToStart);
                    journeyThreadMap.put(trainToStart.getTrainId(), newTrainThread);
                    newTrainThread.start();
                    System.out.println(trainToStart.getTrainId() + ": train started its journey.");
                } else {
                    System.out.println(trainToStart.getTrainId() + ": train has already started its journey. ");
                }
            } catch (RouteNotFoundException e) {
                trainToStart.setCanOperate(false);
                throw new RuntimeException(e);
            }
        } else if (trainToStart != null && !trainToStart.canOperate()) {
            System.out.println("Train: " + trainToStart.getTrainId() + " has a breakdown.");
        }

    }


    public void generateTrainCompositions(int trainCount, int stationCount, int connectionsPerStation) {
        generateLocomotives(trainCount);
        generateCarriages(trainCount * 10);
        generateStations(stationCount);
        generateConnections(connectionsPerStation);
        List<Station> stationList = connectionGraph.getStations().stream().toList();
        for (int i = 0; i < trainCount; i++) {
            Station startStation = stationList.get((int) (Math.random() * stationList.size()));
            Station endStation = stationList.get((int) (Math.random() * stationList.size()));
            while (startStation.equals(endStation)) {
                endStation = stationList.get((int) (Math.random() * stationList.size()));
            }
            Locomotive locomotive = unattachedLocomotives.firstElement();
            TrainComposition trainComposition = new TrainComposition(connectionGraph, locomotive, startStation, endStation);
            unattachedLocomotives.remove(locomotive);
            int carriagesToAttach = (int) (Math.random() * (10 - 5) + 5);
            int loopCounter = 0;
            while (carriagesToAttach > loopCounter) {
                try {
                    Carriage carriageToAttach = unattachedCarriages.firstElement();
                    trainComposition.addCarriage(carriageToAttach);
                    unattachedCarriages.remove(carriageToAttach);
                } catch (ExcessiveCarriageCountException e) {
                    System.out.println(trainComposition.getTrainId() + " : " + e.getMessage());
                } catch (ExcessiveCarriageWeightException e) {
                    System.out.println(trainComposition.getTrainId() + " : " + e.getMessage());
                }
                loopCounter++;
            }
            trains.add(trainComposition);
        }

    }

    public void createNewTrainComposition() {
        System.out.println("Available locomotives: \n" + unattachedLocomotives.toString());
        System.out.println("Enter locomotive identifier. ");
        Scanner sc = new Scanner(System.in);
        String locomotiveId = sc.nextLine();
        List<Locomotive> locomotive = unattachedLocomotives.stream().filter(loc -> loc.getIdentificationNumber().equals(locomotiveId)).toList();
        if (locomotive.size() == 1) {
            System.out.println("Current schedule: \n" + connectionGraph.toString());
            System.out.println("Enter the name of the starting station. ");
            Station stationA = new Station(sc.nextLine());
            System.out.println("Enter the name of the destination station. ");
            Station stationB = new Station(sc.nextLine());
            if (connectionGraph.containsStation(stationA) && connectionGraph.containsStation(stationB)) {
                TrainComposition trainComposition = new TrainComposition(connectionGraph, locomotive.get(0), stationA, stationB);
                trains.add(trainComposition);
                unattachedLocomotives.remove(locomotive.get(0));
            }
        }
    }

    public TrainComposition selectTrainComposition(Vector<TrainComposition> compositions, String selectionPrompt) {
        List<String> trainIds = compositions.stream().map(TrainComposition::getTrainId).toList();
        TrainComposition selectedComposition = null;
        System.out.println("Available compositions: \n" + trainIds.toString());
        System.out.println(selectionPrompt);
        Scanner scanner = new Scanner(System.in);
        String trainId = scanner.nextLine();
        List<TrainComposition> matchingTrains = compositions.stream().filter(comp -> comp.getTrainId().equals(trainId)).toList();
        if (matchingTrains.size() == 1) {
            selectedComposition = matchingTrains.get(0);
        }
        return selectedComposition;
    }

    public ConnectionGraph getConnectionGraph() {
        return connectionGraph;
    }

}
