package Projekt1.Station;

import Projekt1.Composition.TrainComposition;

import java.util.ArrayList;
import java.util.List;

public class Connection {

    private Station stationA;
    private Station stationB;
    private int distance;
    private boolean occupied = false;
    private List<TrainComposition> waitingTrainQueue;

    public Connection(Station stationA, Station stationB, int distance) {
        this.stationA = stationA;
        this.stationB = stationB;
        this.distance = distance;
        waitingTrainQueue = new ArrayList<>();
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void occupy() {
        this.occupied = true;
    }

    public void release() {
        this.occupied = false;
    }

    public Station getStationA() {
        return stationA;
    }

    public Station getStationB() {
        return stationB;
    }

    public void setStationA(Station stationA) {
        this.stationA = stationA;
    }

    public void setStationB(Station stationB) {
        this.stationB = stationB;
    }

    public int getDistance() {
        return distance;
    }

    public void setDistance(int distance) {
        this.distance = distance;
    }

    public void addTrainToWaitingQueue(TrainComposition trainComposition) {
        waitingTrainQueue.add(trainComposition);
    }

    public void removeTrainFromWaitingQueue(TrainComposition trainComposition) {
        waitingTrainQueue.remove(trainComposition);
    }

    public int getTrainQueueIndex(TrainComposition trainComposition) {
        return waitingTrainQueue.indexOf(trainComposition);
    }

    public int getWaitingQueueSize() {
        return waitingTrainQueue.size();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this)
            return true;
        if (!(obj instanceof Connection))
            return false;
        Connection connection = (Connection) obj;
        return (connection.getStationA().equals(this.getStationA()) && connection.getStationB().equals(this.getStationB()));
    }

    @Override
    public int hashCode() {
        final int prime = 7;
        int result = 1;
        result = prime * result + ((stationA == null) ? 0 : stationA.hashCode());
        result = prime * result + ((stationB == null) ? 0 : stationB.hashCode());
        return result;
    }

    @Override
    public String toString() {
        return "Connection [ " +
                "stationA: " + stationA +
                ", stationB: " + stationB +
                ", distance: " + distance +
                ", occupied: " + occupied +
                ']';
    }
}
