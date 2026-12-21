package day.two;

import java.util.Comparator;
import java.util.stream.Collectors;

public class Day2 {

    public int solve(String input) {
        String program = input;
        String waypoints = "roygbvroygbv";
        String currentWaypoint = "r";
        int currentInstructionPointer = 0;
        int distance = 0;
        while (currentInstructionPointer < program.length()) {
            String nextWaypoint = program.substring(currentInstructionPointer, currentInstructionPointer+1);
            int indexOfCurrentWayPoint = waypoints.indexOf(currentWaypoint);
            distance += waypoints.indexOf(nextWaypoint, indexOfCurrentWayPoint + 1) - indexOfCurrentWayPoint;
            currentWaypoint = nextWaypoint;
            currentInstructionPointer++;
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
