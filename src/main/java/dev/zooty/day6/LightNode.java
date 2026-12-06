package dev.zooty.day6;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

@Getter
@RequiredArgsConstructor
@EqualsAndHashCode
public class LightNode {
    public record NodeDistance(LightNode node, int distance) {}

    private final int id;
    @EqualsAndHashCode.Exclude
    private final Set<LightNode> connections = new HashSet<>();

    public void addConnection(LightNode newConnectedNode) {
        this.connections.add(newConnectedNode);
        newConnectedNode.connections.add(this);
    }

    public Set<NodeDistance> getNodeDistances() {
        LinkedList<NodeDistance> queue = new LinkedList<>(List.of(new NodeDistance(this, 0)));
        HashSet<NodeDistance> visited = new HashSet<>();
        while (!queue.isEmpty()) {
            NodeDistance current = queue.poll();
            for (LightNode neighbour : current.node.getConnections()) {
                if (visited.stream().noneMatch(visitedNode -> visitedNode.node.id == neighbour.id)) {
                    NodeDistance newDistance = new NodeDistance(neighbour, current.distance + 1);
                    visited.add(newDistance);
                    queue.add(newDistance);
                }
            }
        }
        return visited;
    }
}
