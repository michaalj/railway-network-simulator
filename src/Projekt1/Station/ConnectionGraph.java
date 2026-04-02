package Projekt1.Station;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ConnectionGraph {
    private Map<Station, List<Connection>> schedule = new ConcurrentHashMap<>();

    public Set<Station> getStations() {
        return schedule.keySet();
    }

    public boolean containsStation(Station station) {
        return schedule.containsKey(station);
    }

    public Station addStation(String name) {
        Station newStation = new Station(name);
        schedule.put(newStation, new ArrayList<>());
        return newStation;
    }

    public void addConnection(Station stationA, Station stationB, int distance) {
        Connection connectionA = new Connection(stationA, stationB, distance);
        Connection connectionB = new Connection(stationB, stationA, distance);
        schedule.get(stationA).add(connectionA);
        schedule.get(stationB).add(connectionB);
    }

    public Route findRoute(Station start, Station end) {
        Map<Station, Boolean> visitedStations = new HashMap<>();
        Route foundRoute = null;
        if (schedule.containsKey(start)) {
            Route tempRoute = new Route();
            tempRoute.addStation(start);
            foundRoute = findRouteRecursive(start, end, visitedStations, tempRoute);
        }
        return foundRoute;
    }

    private Route findRouteRecursive(Station current, Station destination, Map<Station, Boolean> visitedStations, Route currentRoute) {
        if (schedule.containsKey(current)) {
            if (current.equals(destination)) {
                return currentRoute;
            }
            visitedStations.put(current, true);
            List<Connection> stationConnections = schedule.get(current);
            for (Connection connection : stationConnections) {
                if (visitedStations.get(connection.getStationB()) == null || !visitedStations.get(connection.getStationB())) {
                    currentRoute.addStation(connection.getStationB());
                    currentRoute.addDistance(connection.getDistance());
                    Route tmp = findRouteRecursive(connection.getStationB(), destination, visitedStations, currentRoute);
                    if (tmp != null && tmp.containsStation(destination)) {
                        return tmp;
                    } else {
                        currentRoute.removeStation(connection.getStationB());
                        currentRoute.subtractDistance(connection.getDistance());
                    }
                }
            }
        }
        return null;
    }

    public Connection findConnection(Station startStation, Station destinationStation) {
        List<Connection> connections = schedule.get(startStation);
        for (Connection connection : connections) {
            if (connection.getStationA().equals(startStation) && connection.getStationB().equals(destinationStation)) {
                return connection;
            }
        }
        return null;
    }


    @Override
    public String toString() {
        String result = "";
        for (Station station : schedule.keySet()) {
            String key = station.toString();
            String value = schedule.get(station).toString();
            result += key + " " + value + "\n";
        }
        return result;
    }
}
