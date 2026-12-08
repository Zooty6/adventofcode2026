package dev.zooty.day7;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.NoSuchElementException;
import java.util.Set;
import java.util.regex.Pattern;

public sealed interface Instruction {
    OperablePoint getLocation(Set<Location> locations, Set<Instruction> cache);

    static Instruction ofInput(String input) {
        return switch (input) {
            case String string when (string.contains("at")) -> new ExactInstruction(string);
            case String string when (string.contains("from")) -> new RelativeInstruction(string);
            case String string when (string.contains("between")) -> new InBetweenInstruction(string);
            default -> throw new IllegalArgumentException("invalid input " + input);
        };
    }

    @EqualsAndHashCode
    final class ExactInstruction implements Instruction {
        private static final String PATTERN = "\\d+,\\d+";
        private final OperablePoint location;

        public ExactInstruction(String command) {
            var split = Pattern.compile(PATTERN).matcher(command).results().findAny().orElseThrow().group(0).split(",");
            this.location = new OperablePoint(Integer.parseInt(split[0]), Integer.parseInt(split[1]));
        }

        @Override
        public OperablePoint getLocation(Set<Location> locations, Set<Instruction> cache) {
            return location;
        }
    }

    @Getter
    @AllArgsConstructor
    @EqualsAndHashCode
    final class RelativeInstruction implements Instruction {
        private static final String PATTERN = "(?<relativeX>[+-]\\d+),(?<relativeY>[+-]\\d+) from (?<id>.*)";
        private final String relativeToId;
        private final OperablePoint distanceFromOther;
        private final String idOfLocation;

        public RelativeInstruction(String command) {
            var matchResult = Pattern.compile(PATTERN).matcher(command).results().findAny().orElseThrow();
            relativeToId = matchResult.group("id");
            distanceFromOther = new OperablePoint(Integer.parseInt(matchResult.group("relativeX")), Integer.parseInt(matchResult.group("relativeY")));
            idOfLocation = command.split(" ")[0];
        }

        @Override
        public OperablePoint getLocation(Set<Location> locations, Set<Instruction> cache) {
            return locations.stream()
                    .filter(otherLocation -> otherLocation.getId().equals(relativeToId))
                    .findAny()
                    .map(location -> location.getLocation(locations, cache))
                    .map(distanceFromOther::addPoint)
                    .orElseThrow(() -> new NoSuchElementException("Can't find location " + relativeToId));
        }
    }

    @Getter
    @EqualsAndHashCode
    final class InBetweenInstruction implements Instruction {
        private static final String PATTERN = "between\\s(?<idA>.*?)\\sand\\s(?<idB>.*)";
        private final String idA;
        private final String idB;

        public InBetweenInstruction(String command) {
            var matchResult = Pattern.compile(PATTERN).matcher(command).results().findAny().orElseThrow();
            String a = matchResult.group("idA");
            String b = matchResult.group("idB");
            idA = a.compareTo(b) > 0 ? a : b;
            idB = a.compareTo(b) <= 0 ? a : b;
        }

        @Override
        public OperablePoint getLocation(Set<Location> locations, Set<Instruction> cache) {
            var locationA = locations.stream().filter(otherLocation -> otherLocation.getId().equals(idA)).findAny().orElseThrow().getLocation(locations, cache);
            var locationB = locations.stream().filter(otherLocation -> otherLocation.getId().equals(idB)).findAny().orElseThrow().getLocation(locations, cache);
            return locationA.inBetween(locationB);
        }
    }

    @EqualsAndHashCode
    @RequiredArgsConstructor
    final class OnEdge implements Instruction {
        private final String idEdge;
        private final String idMiddle;

        @Override
        public OperablePoint getLocation(Set<Location> locations, Set<Instruction> cache) {
            var locationEdge = locations.stream().filter(otherLocation -> otherLocation.getId().equals(idEdge)).findAny().orElseThrow().getLocation(locations, cache);
            var locationMiddle = locations.stream().filter(otherLocation -> otherLocation.getId().equals(idMiddle)).findAny().orElseThrow().getLocation(locations, cache);
            return locationEdge.otherEdge(locationMiddle);
        }
    }
}
