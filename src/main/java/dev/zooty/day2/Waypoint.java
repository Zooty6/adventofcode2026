package dev.zooty.day2;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class Waypoint {
    private final WaypointType type;
    private Waypoint nextWaypoint;

    public Waypoint addNextWaypoint(Waypoint nextWaypoint) {
        this.nextWaypoint = nextWaypoint;
        return nextWaypoint;
    }

    public Waypoint addNextWaypoint(WaypointType nextWaypointType) {
        this.nextWaypoint = new Waypoint(nextWaypointType);
        return nextWaypoint;
    }
}
