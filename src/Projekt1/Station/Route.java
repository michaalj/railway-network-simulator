package Projekt1.Station;

import java.util.ArrayList;
import java.util.List;

public class Route {

    private List<Station> stationList;
    private int routeLength;

    public Route() {
        stationList = new ArrayList<>();
        this.routeLength = 0;
    }

    public Station findNextStation(Station station) {
        int index = stationList.indexOf(station);
        int nextIndex = index + 1;
        return stationList.get(nextIndex);
    }

    public int getRouteLength() {
        return routeLength;
    }

    public void addStation(Station station) {
        stationList.add(station);
    }

    public boolean containsStation(Station station) {
        return stationList.contains(station);
    }

    public void addDistance(int segment) {
        routeLength += segment;
    }

    public void removeStation(Station station) {
        stationList.remove(station);
    }

    public void subtractDistance(int segmentToRemove) {
        routeLength -= segmentToRemove;
    }

    @Override
    public String toString() {
        return "Route: " +
                "\nrouteLength = " + routeLength +
                "\nstation list [ " + stationList + ']';
    }
}
