package Projekt1.Composition;

import Projekt1.Exceptions.*;
import Projekt1.Station.ConnectionGraph;
import Projekt1.Station.Connection;
import Projekt1.Station.Station;
import Projekt1.Station.Route;
import Projekt1.Carriages.Locomotive;
import Projekt1.Carriages.Carriage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class TrainComposition implements Runnable {

    private static final Random random = new Random();

    private static final int TIME_UNIT = 5;
    private int maxTowingCapacity = 0;
    private int maxCarriageCount = 0;
    private int maxElectricalCarriageCount = 0;
    private double speed = 0;
    private ConnectionGraph connectionGraph;
    private static int counter = 0;
    private String trainId;

    private List<Carriage> carriages = new ArrayList<>();
    private List<Locomotive> locomotives = new ArrayList<>();
    private Station startStation;
    private Station endStation;
    private Route trainRoute;

    private int connectionDistanceTravelled;

    private int routeKilometerCounter;
    private Station lastStation;
    private Connection currentConnection;
    private boolean canOperate = true;
    private int remainingDistance = 0;

    public TrainComposition(ConnectionGraph connectionGraph, Locomotive locomotive, Station startStation, Station endStation) {
        this.trainId = "Train" + ++counter;
        try {
            addLocomotive(locomotive);
        } catch (LocomotiveAdditionException e) {
            e.printStackTrace();
        }
        this.connectionGraph = connectionGraph;
        this.speed = (Math.random() * 30) + 50;
        this.startStation = startStation;
        this.endStation = endStation;
        this.lastStation = startStation;
    }

    public void modifySpeed() {
        try {
            this.speed += speed * 0.03 * (random.nextBoolean() ? -1 : 1);
            if (speed >= 200) {
                throw new RailroadHazard("Train is travelling over 200km/h");
            }
        } catch (RailroadHazard railroadHazard) {
            System.out.println(this.getTrainId() + " : " + railroadHazard.getMessage());
        }
    }

    public void calculateRoute() throws RouteNotFoundException {
        trainRoute = connectionGraph.findRoute(startStation, endStation);
        if (trainRoute == null) {
            throw new RouteNotFoundException("Cannot calculate route for stations: " + startStation + " " + endStation);
        }
    }

    public int getRemainingDistance() {
        if (trainRoute == null) {
            return 0;
        } else {
            return (trainRoute.getRouteLength() - routeKilometerCounter);
        }
    }

    public List<Locomotive> getLocomotives() {
        return locomotives;
    }

    public List<Carriage> getCarriages() {
        return carriages;
    }

    public boolean canOperate() {
        return canOperate;
    }

    public void setCanOperate(boolean canOperate) {
        this.canOperate = canOperate;
    }

    public String getTrainId() {
        return trainId;
    }


    public void addCarriage(Carriage carriage) throws ExcessiveCarriageCountException, ExcessiveCarriageWeightException {
        if (this.maxCarriageCount <= carriages.size()) {
            throw new ExcessiveCarriageCountException("Too many carriages! Cannot add carriage to composition. ");
        }
        int totalCarriageWeight = carriages.stream().mapToInt(w -> w.getGrossWeight()).sum();
        if (this.maxTowingCapacity < carriage.getGrossWeight() + totalCarriageWeight) {
            throw new ExcessiveCarriageWeightException("Maximum carriage weight exceeded! Cannot add carriage to composition. ");
        }
        if (carriage.isConnected()) {
            long electricalCount = carriages.stream().filter(w -> w.isConnected()).count();
            if (this.maxElectricalCarriageCount < electricalCount + 1) {
                throw new ExcessiveCarriageCountException("Too many electrical carriages! Cannot add carriage to composition. ");
            }
        }
        carriages.add(carriage);
    }

    public void removeCarriage(Carriage carriage) throws CarriageRemovalException {
        if (!carriages.contains(carriage))
            throw new CarriageRemovalException("The composition does not contain any carriage that could be removed. ");
        carriages.remove(carriage);
    }

    public void reloadCarriages() {
        for (Carriage carriage : carriages) {
            carriage.loadCarriage();
        }
    }

    public void addLocomotive(Locomotive locomotive) throws LocomotiveAdditionException {
        if (locomotives.size() < 3) {
            this.maxTowingCapacity += locomotive.getMaxTowingCapacity();
            this.maxCarriageCount += locomotive.getMaxCarriages();
            this.maxElectricalCarriageCount += locomotive.getMaxElectricalGridCarriages();
            this.locomotives.add(locomotive);
        } else {
            throw new LocomotiveAdditionException("Cannot add locomotive! Train composition already has the maximum number of locomotives.");
        }
    }

    public void removeLocomotive(Locomotive locomotive, boolean fullRemovalFromComposition) throws LocomotiveRemovalException {
        if (locomotives.size() == 1 && fullRemovalFromComposition == false) {
            throw new LocomotiveRemovalException("Failed to remove locomotive. At least one locomotive must remain in the composition.");
        } else if ((maxTowingCapacity - locomotive.getMaxTowingCapacity()) < carriages.stream().mapToInt(Carriage::getGrossWeight).sum()) {
            throw new LocomotiveRemovalException("Failed to remove locomotive. The remaining locomotives cannot tow this train. ");
        } else if ((maxCarriageCount - locomotive.getMaxCarriages()) < carriages.size()) {
            throw new LocomotiveRemovalException("Failed to remove locomotive. The remaining locomotives cannot support the current carriage count. ");
        } else if ((maxElectricalCarriageCount - locomotive.getMaxElectricalGridCarriages()) < carriages.stream().filter(carriage -> carriage.isConnected()).count()) {
            throw new LocomotiveRemovalException("Failed to remove locomotive. The remaining locomotives cannot support the current electrical carriage count. ");
        }
        this.maxTowingCapacity -= locomotive.getMaxTowingCapacity();
        this.maxCarriageCount -= locomotive.getMaxCarriages();
        this.maxElectricalCarriageCount -= locomotive.getMaxElectricalGridCarriages();
        locomotives.remove(locomotive);

    }

    public void waitFor(long waitTime) {
        try {
            Thread.sleep(waitTime);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void run() {
        try {
            main_loop:
            while (canOperate) {
                modifySpeed();
                if (currentConnection == null) {
                    Station stationA = (lastStation == null ? startStation : lastStation);
                    Station stationB = trainRoute.findNextStation(stationA);
                    Connection connection = connectionGraph.findConnection(stationA, stationB);
                    if (connection == null) {
                        System.out.println(this.getTrainId() + ": No connection between stations: " +
                                stationA + " " + stationB + ". Train will be stopped, please correct the route.");
                        this.setCanOperate(false);
                        break main_loop;
                    } else {
                        synchronized (this) {
                            if (connection.isOccupied()) {
                                if (connection.getTrainQueueIndex(this) >= 0) {
                                    waitFor(1000);
                                    continue;
                                } else {
                                    connection.addTrainToWaitingQueue(this);
                                    waitFor(1000);
                                    continue;
                                }
                            } else {
                                if (connection.getWaitingQueueSize() > 0) {
                                    int queuePosition = connection.getTrainQueueIndex(this);
                                    if (queuePosition == 0) {
                                        connection.occupy();
                                        currentConnection = connection;
                                    } else if (queuePosition == -1) {
                                        connection.addTrainToWaitingQueue(this);
                                        waitFor(1000);
                                        continue;
                                    } else if (queuePosition > 0) {
                                        waitFor(1000);
                                        continue;
                                    }
                                } else {
                                    connection.occupy();
                                    currentConnection = connection;
                                }
                            }
                        }
                    }
                }
                if (currentConnection != null) {
                    int segmentTravelled = ((int) (speed * TIME_UNIT)) / 60;
                    if (segmentTravelled + connectionDistanceTravelled > currentConnection.getDistance()) {
                        segmentTravelled = currentConnection.getDistance() - connectionDistanceTravelled;
                    }
                    connectionDistanceTravelled += segmentTravelled;
                    routeKilometerCounter += segmentTravelled;
                    if (connectionDistanceTravelled == currentConnection.getDistance()) {
                        connectionDistanceTravelled = 0;
                        lastStation = currentConnection.getStationB();
                        synchronized (this) {
                            currentConnection.removeTrainFromWaitingQueue(this);
                            currentConnection.release();
                        }
                        currentConnection = null;
                        if (endStation.equals(lastStation)) {
                            System.out.println(this.trainId + ": arrived at destination station.");
                            waitFor(30000);
                            routeKilometerCounter = 0;
                            Station temp = endStation;
                            endStation = startStation;
                            startStation = temp;
                            calculateRoute();
                        } else {
                            waitFor(2000);
                        }
                        continue;
                    }
                    waitFor(1000);

                }
            }
        } catch (RouteNotFoundException ex) {
            this.setCanOperate(false);
            ex.printStackTrace();
        }
    }

    public void releaseConnection() {
        if (currentConnection != null) {
            synchronized (this) {
                currentConnection.removeTrainFromWaitingQueue(this);
                currentConnection.release();
            }
        }
    }

    public void sortCarriages() {
        this.carriages.sort(new Comparator<Carriage>() {
            @Override
            public int compare(Carriage o1, Carriage o2) {
                return o1.getWeight() - o2.getWeight();
            }
        });
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this)
            return true;
        if (!(obj instanceof TrainComposition))
            return false;
        TrainComposition trainComposition = (TrainComposition) obj;
        return (trainComposition.getTrainId().equals(this.getTrainId()));
    }

    @Override
    public int hashCode() {
        final int prime = 7;
        int result = 1;
        result = prime * result + ((trainId == null) ? 0 : trainId.hashCode());
        return result;
    }

    @Override
    public String toString() {
        String segmentPercent, routePercent;
        if (trainRoute == null) {
            routePercent = "0";
        } else {
            routePercent = Long.toString(Math.round(((double) (routeKilometerCounter / (double) (trainRoute.getRouteLength()) * 100.00))));
            remainingDistance = trainRoute.getRouteLength() - routeKilometerCounter;
        }
        if (currentConnection == null) {
            segmentPercent = "0";
        } else {
            segmentPercent = Long.toString(Math.round(((double) connectionDistanceTravelled / (double) (currentConnection.getDistance()) * 100.00)));
        }
        return "\nTrainComposition [ " +
                " ID: " + trainId +
                ", speed: " + speed +
                ", maxTowingCapacity: " + maxTowingCapacity +
                ", maxCarriageCount: " + maxCarriageCount +
                ", maxElectricalCarriageCount: " + maxElectricalCarriageCount +
                ", remainingDistance: " + remainingDistance +
                ", % routeCompleted: " + routePercent +
                ", % segmentCompleted: " + segmentPercent +
                ", startStation: " + startStation +
                ", endStation: " + endStation +
                ", breakdown: " + (!canOperate) +
                ", \nCarriages: " + carriages.toString() + " ]";
    }
}
