package dev.zooty.day6;

import java.io.BufferedReader;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class LightingSystem {
    private final Set<LightNode> lightNodes = new HashSet<>();

    private record ConnectionIds(Integer id, Set<Integer> connections) {}

    public LightingSystem(BufferedReader reader) {
        reader.lines()
                .map(this::parseInput)
                .forEach(this::loadInput);
    }

    private ConnectionIds parseInput(String input) {
        String[] split = input.split("-");
        return new ConnectionIds(Integer.parseInt(split[0]),
                Arrays.stream(split[1].split(","))
                        .map(Integer::parseInt)
                        .collect(Collectors.toSet()));
    }

    private void loadInput(ConnectionIds newConnectionIds) {
        LightNode newNode = getOrCreateNew(newConnectionIds.id);
        newConnectionIds.connections.stream().map(this::getOrCreateNew).forEach(newNode::addConnection);
    }

    private LightNode getOrCreateNew(int id) {
        LightNode newNode = lightNodes.stream().filter(lightNode -> lightNode.getId() == id).findAny().orElse(new LightNode(id));
        lightNodes.add(newNode);
        return newNode;
    }

    public int getMiddleId() {
        return lightNodes.stream()
                .filter(node -> node.getConnections().size() == 2)
                .limit(3)
                .flatMap(node -> node.getNodeDistances().stream())
                .collect(Collectors.groupingBy(distancesFromNode -> distancesFromNode.node().getId()))
                .values()
                .stream()
                .filter(LightingSystem::allNodesAreSameDistance)
                .findAny()
                .map(List::getFirst)
                .orElseThrow()
                .node()
                .getId();
    }

    public String get2026Coordinates() {
        return null;
    }

    private static boolean allNodesAreSameDistance(List<LightNode.NodeDistance> nodeDistances) {
        int distance = nodeDistances.getFirst().distance();
        for (LightNode.NodeDistance nodeDistance : nodeDistances) {
            if (nodeDistance.distance() != distance) {
                return false;
            }
        }
        return true;
    }
}
