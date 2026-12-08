package dev.zooty.day7;

import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Set;

@Getter
@EqualsAndHashCode
public class Location {
    private final String id;
    @EqualsAndHashCode.Exclude
    private final Set<Location> aliasLocations = new HashSet<>();
    @EqualsAndHashCode.Exclude
    private final List<Instruction> instructions = new ArrayList<>();

    public Location(String input) {
        var split = input.split("\\s");
        id = split[0];
        instructions.add(Instruction.ofInput(input));
    }

    public Location(String id, Instruction instruction) {
        this.id = id;
        instructions.add(instruction);
    }

    public void addInstructions(Collection<Instruction> instructions) {
        this.instructions.addAll(instructions);
        this.aliasLocations.forEach(location -> location.instructions.addAll(instructions));
    }

    public OperablePoint getLocation(Set<Location> locations) {
        return getLocation(locations, new HashSet<>());
    }

    public OperablePoint getLocation(Set<Location> locations, Set<Instruction> cache) {
        return instructions.stream()
                .map(instruction -> {
                    try {
                        cache.add(instruction);
                        return Optional.of(instruction.getLocation(locations, cache));
                    } catch (Exception _) {
                        return Optional.<OperablePoint>empty();
                    }
                }).filter(Optional::isPresent)
                .map(Optional::get)
                .findAny()
                .orElseThrow(() -> new NoSuchElementException("No possible instruction for location: " + id));
    }

    public void addInstruction(Instruction instruction) {
        instructions.add(instruction);
    }
}
