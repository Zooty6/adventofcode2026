package dev.zooty.day7;

import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

public class VolcanoMap {
    private final Set<Location> locations = new HashSet<>();

    public VolcanoMap(BufferedReader reader) {
        registerLocations(reader);
        findAlternateNames();
        connectBackwards();
    }

    private void connectBackwards() {
        record NewInstruction(String locationId, Instruction instruction) {}
        var newInstructions = new ArrayList<NewInstruction>();
        var newLocations = new ArrayList<Location>();
        for (Location location : locations) {
            for (Instruction instruction : location.getInstructions()) {
                switch (instruction) {
                    case Instruction.RelativeInstruction relativeInstruction -> locations
                            .stream()
                            .filter(loc -> loc.getId().equals(relativeInstruction.getRelativeToId()))
                            .findAny()
                            .ifPresentOrElse(loc -> newInstructions.add(new NewInstruction(loc.getId(), new Instruction.RelativeInstruction(location.getId(),
                                            relativeInstruction.getDistanceFromOther().inverse(), loc.getId()))),
                                    () -> newLocations.add(new Location(relativeInstruction.getRelativeToId(), new Instruction.RelativeInstruction(location.getId(),
                                            relativeInstruction.getDistanceFromOther().inverse(), location.getId()))));
                    case Instruction.InBetweenInstruction inBetweenInstruction -> {
                        newInstructions.add(new NewInstruction(location.getId(), new Instruction.OnEdge(inBetweenInstruction.getIdA(), location.getId())));
                        newInstructions.add(new NewInstruction(location.getId(), new Instruction.OnEdge(inBetweenInstruction.getIdB(), location.getId())));
                    }
                    default -> { /* do nothing */ }
                }
            }
        }
        locations.addAll(newLocations);
        newInstructions.forEach(newInstruction -> locations.stream().filter(location -> location.getId().equals(newInstruction.locationId)).findAny().orElseThrow().addInstruction(newInstruction.instruction));
    }

    private void findAlternateNames() {
        locations.stream()
                .collect(Collectors.groupingBy(Location::getInstructions))
                .values()
                .stream()
                .filter(locationGroup -> locationGroup.size() > 1)
                .forEach(locationGroup -> locationGroup
                        .forEach(location -> location.getAliasLocations()
                                .addAll(locationGroup
                                        .stream()
                                        .filter(id -> !id.equals(location))
                                        .toList())));
    }

    private void registerLocations(BufferedReader reader) {
        reader.lines()
                .map(Location::new)
                .forEach(this::registerLocation);
    }

    private void registerLocation(Location newLocation) {
        if (locations.contains(newLocation)) {
            var oldLocation = locations.stream().filter(location -> location.getId().equals(newLocation.getId())).findAny().orElseThrow();
            oldLocation.addInstructions(newLocation.getInstructions());
        } else {
            locations.add(newLocation);
        }
    }

    public String getShovelLocation() {
        return locations.stream()
                .filter(location -> "SHOVEL".equals(location.getId()))
                .findAny()
                .map(location -> location.getLocation(locations))
                .map(location -> "%d,%d".formatted((int) location.getX(), (int) location.getY()))
                .orElseThrow();
    }

    public String getXLocation() {
        return locations.stream()
                .filter(location -> "X".equals(location.getId()))
                .findAny()
                .map(location -> location.getLocation(locations))
                .map(location -> "%d,%d".formatted((int) location.getX(), (int) location.getY()))
                .orElseThrow();
    }
}
