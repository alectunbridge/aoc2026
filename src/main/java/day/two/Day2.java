package day.two;

import java.util.Comparator;
import java.util.stream.Collectors;

public class Day2 {

    private static final String WAYPOINT_ORDER = "roygbv";
    private static final String REARRANGEMENT_ORDER = "rvbgyo";

    public int solve(String input) {
        int currentWaypointIndex = 0;
        int distance = 0;

        for (char nextWaypoint : input.toCharArray()) {
            int nextWaypointIndex = WAYPOINT_ORDER.indexOf(nextWaypoint);
            int stepsForward = nextWaypointIndex - currentWaypointIndex;
            if (stepsForward <= 0) {
                stepsForward += WAYPOINT_ORDER.length();
            }
            distance += stepsForward;
            currentWaypointIndex = nextWaypointIndex;
        }

        return distance;
    }

    public String rearrange(String input) {
        return input.chars()
                .mapToObj(c -> String.valueOf((char) c))
                .sorted(Comparator.comparingInt(REARRANGEMENT_ORDER::indexOf))
                .collect(Collectors.joining());
    }
}
