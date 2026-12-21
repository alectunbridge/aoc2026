package day.two;

import java.util.Comparator;
import java.util.stream.Collectors;

public class Day2 {

    public int solve(String input) {
        String waypoints = "roygbv";
        int currentWaypointIndex = 0;
        int distance = 0;

        for (char nextWaypoint : input.toCharArray()) {
            int nextWaypointIndex = waypoints.indexOf(nextWaypoint);
            int stepsForward = nextWaypointIndex - currentWaypointIndex;
            if (stepsForward <= 0) {
                stepsForward += waypoints.length();
            }
            distance += stepsForward;
            currentWaypointIndex = nextWaypointIndex;
        }

        return distance;
    }

    public String rearrange(String input) {
        String waypointSequence = "rvbgyo";

        return input.chars()
                .mapToObj(c -> String.valueOf((char) c))
                .sorted(Comparator.comparingInt(waypointSequence::indexOf))
                .collect(Collectors.joining());
    }
}
