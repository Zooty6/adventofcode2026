package dev.zooty.day2;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import static dev.zooty.day2.WaypointType.BLUE;
import static dev.zooty.day2.WaypointType.GREEN;
import static dev.zooty.day2.WaypointType.ORANGE;
import static dev.zooty.day2.WaypointType.RED;
import static dev.zooty.day2.WaypointType.VIOLET;
import static dev.zooty.day2.WaypointType.YELLOW;

public class Robot {
    private final List<WaypointType> program;
    private final Waypoint firstWaypoint;

    public Robot(String programString) {
        firstWaypoint = createWaypointMap();
        program = Stream.concat(Stream.of(RED), programString.chars()
                        .mapToObj(character -> WaypointType.ofCharacter((char) character)))
                .toList();
    }

    public int getTotalDistance() {
        return getTotalDistance(program);
    }

    private int getTotalDistance(List<WaypointType> program) {
        return IntStream.range(1, program.size())
                .map(i -> getDistance(program.get(i - 1), program.get(i)))
                .sum();
    }

    public int getLongestDistance() {
        List<WaypointType> oldProgram = new LinkedList<>(program);
        List<WaypointType> newProgram = new ArrayList<>(program.size());
        newProgram.add(oldProgram.getFirst());
        oldProgram.removeFirst();
        while (!oldProgram.isEmpty()) {
            int longestIndex = findNextLongestIndex(newProgram.getLast(), oldProgram);
            newProgram.add(oldProgram.get(longestIndex));
            oldProgram.remove(longestIndex);
        }
        return getTotalDistance(newProgram);
    }

    private int findNextLongestIndex(WaypointType from, List<WaypointType> program) {
        return IntStream.range(0, program.size())
                .boxed()
                .max((i1, i2) -> Integer.compare(getDistance(from, program.get(i1)), getDistance(from, program.get(i2))))
                .orElseThrow();
    }

    private int getDistance(WaypointType from, WaypointType to) {
        Waypoint iterator = getWaypoint(from).getNextWaypoint();
        int distance = 1;
        while (iterator.getType() != to) {
            distance++;
            iterator = iterator.getNextWaypoint();
        }
        return distance;
    }

    private Waypoint getWaypoint(WaypointType from) {
        Waypoint iterator = firstWaypoint;
        while (from != iterator.getType()) {
            iterator = iterator.getNextWaypoint();
        }
        return iterator;
    }

    private Waypoint createWaypointMap() {
        Waypoint first = new Waypoint(RED);
        return first.addNextWaypoint(ORANGE)
                .addNextWaypoint(YELLOW)
                .addNextWaypoint(GREEN)
                .addNextWaypoint(BLUE)
                .addNextWaypoint(VIOLET)
                .addNextWaypoint(first);
    }
}
