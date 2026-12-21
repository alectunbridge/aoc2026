package day.two;

public class Day2 {
    public Day2() {
    }

    public int solve(String input) {
        StringBuilder program = new StringBuilder(input);
        String waypoints = "roygbvroygbv";
        String currentWaypoint = "r";
        int distance = 0;
        while (!program.isEmpty()) {
            String nextWaypoimt = program.substring(0, 1);
            program.delete(0, 1);
            int indexOfCurrentWayPoint = waypoints.indexOf(currentWaypoint);
            distance += waypoints.indexOf(nextWaypoimt, indexOfCurrentWayPoint + 1) - indexOfCurrentWayPoint;
            currentWaypoint = nextWaypoimt;
        }
        return distance;
    }
}
