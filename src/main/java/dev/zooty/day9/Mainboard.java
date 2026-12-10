package dev.zooty.day9;

import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.IntStream;

import static dev.zooty.day9.Tile.ABOVE_LEFT_TRACE;
import static dev.zooty.day9.Tile.ABOVE_RIGHT_TRACE;
import static dev.zooty.day9.Tile.BELOW_LEFT_TRACE;
import static dev.zooty.day9.Tile.BELOW_RIGHT_TRACE;
import static dev.zooty.day9.Tile.DAMAGED_TRACE;
import static dev.zooty.day9.Tile.HORIZONTAL_TRACE;
import static dev.zooty.day9.Tile.OBSTRUCTION;
import static dev.zooty.day9.Tile.VERTICAL_TRACE;

public class Mainboard {
    private record NeighbourTiles(Tile above, Tile right, Tile below, Tile left) {}

    private static final Set<Tile> canGoLeft = Set.of(DAMAGED_TRACE, HORIZONTAL_TRACE, ABOVE_RIGHT_TRACE, BELOW_RIGHT_TRACE);
    private static final Set<Tile> canGoRight = Set.of(DAMAGED_TRACE, HORIZONTAL_TRACE, ABOVE_LEFT_TRACE, BELOW_LEFT_TRACE);
    private static final Set<Tile> canGoAbove = Set.of(DAMAGED_TRACE, VERTICAL_TRACE, BELOW_RIGHT_TRACE, BELOW_LEFT_TRACE);
    private static final Set<Tile> canGoBelow = Set.of(DAMAGED_TRACE, VERTICAL_TRACE, ABOVE_LEFT_TRACE, ABOVE_RIGHT_TRACE);
    private static final Set<Tile> canOnlyGoLeft = Set.of(HORIZONTAL_TRACE, ABOVE_RIGHT_TRACE, BELOW_RIGHT_TRACE);
    private static final Set<Tile> canOnlyGoRight = Set.of(HORIZONTAL_TRACE, ABOVE_LEFT_TRACE, BELOW_LEFT_TRACE);
    private static final Set<Tile> canOnlyGoAbove = Set.of(VERTICAL_TRACE, BELOW_RIGHT_TRACE, BELOW_LEFT_TRACE);
    private static final Set<Tile> canOnlyGoBelow = Set.of(VERTICAL_TRACE, ABOVE_LEFT_TRACE, ABOVE_RIGHT_TRACE);

    private final List<ArrayList<Tile>> board;

    public Mainboard(BufferedReader reader) {
        board = reader.lines()
                .map(line -> new ArrayList<>(line.chars()
                        .mapToObj(charInt -> Tile.ofCharacter((char) charInt))
                        .toList()))
                .toList();
    }

    public long getTimeToPrint() {
        addMissingTraces();
        return IntStream.range(0, board.size())
                .mapToLong(rowIndex -> IntStream.range(0, board.getFirst().size())
                        .mapToLong(columnIndex -> board.get(rowIndex).get(columnIndex).getBasePrintTime() * (1 + rowIndex + columnIndex * 1000L))
                        .sum())
                .sum();
    }

    private void addMissingTraces() {
        AtomicBoolean addedNewTile = new AtomicBoolean(false);
        do {
            addedNewTile.set(false);
            IntStream.range(0, board.size())
                    .forEach(rowIndex -> IntStream.range(0, board.getFirst().size())
                            .forEach(columnIndex -> {
                                if (tryAdd(rowIndex, columnIndex)) addedNewTile.set(true);
                            }));
        } while (addedNewTile.get());
    }

    private boolean tryAdd(int rowIndex, int columnIndex) {
        Tile tile = board.get(rowIndex).get(columnIndex);
        if (tile != DAMAGED_TRACE) return false;

        var neighboursTiles = getNeighbours(rowIndex, columnIndex);
        return switch (neighboursTiles) {
            case NeighbourTiles neighbour when (verticalNeeded(neighbour)) -> {
                board.get(rowIndex).set(columnIndex, VERTICAL_TRACE);
                yield true;
            }
            case NeighbourTiles neighbour when (horizontalNeeded(neighbour)) -> {
                board.get(rowIndex).set(columnIndex, HORIZONTAL_TRACE);
                yield true;
            }
            case NeighbourTiles neighbour when (belowRightNeeded(neighbour)) -> {
                board.get(rowIndex).set(columnIndex, BELOW_RIGHT_TRACE);
                yield true;
            }
            case NeighbourTiles neighbour when (belowLeftNeeded(neighbour)) -> {
                board.get(rowIndex).set(columnIndex, BELOW_LEFT_TRACE);
                yield true;
            }
            case NeighbourTiles neighbour when (aboveRightNeeded(neighbour)) -> {
                board.get(rowIndex).set(columnIndex, ABOVE_RIGHT_TRACE);
                yield true;
            }
            case NeighbourTiles neighbour when (aboveLeftNeeded(neighbour)) -> {
                board.get(rowIndex).set(columnIndex, ABOVE_LEFT_TRACE);
                yield true;
            }
            default -> false;
        };
    }

    private boolean aboveLeftNeeded(NeighbourTiles neighbour) {
        return canGoAbove.contains(neighbour.above) && !canGoBelow.contains(neighbour.below)
               && canGoLeft.contains(neighbour.left) && !canGoRight.contains(neighbour.right)
               || canOnlyGoAbove.contains(neighbour.above) && canOnlyGoLeft.contains(neighbour.left);
    }

    private boolean aboveRightNeeded(NeighbourTiles neighbour) {
        return canGoAbove.contains(neighbour.above) && !canGoBelow.contains(neighbour.below)
               && !canGoLeft.contains(neighbour.left) && canGoRight.contains(neighbour.right)
               || canOnlyGoAbove.contains(neighbour.above) && canOnlyGoRight.contains(neighbour.right);
    }

    private boolean belowLeftNeeded(NeighbourTiles neighbour) {
        return !canGoAbove.contains(neighbour.above) && canGoBelow.contains(neighbour.below)
               && canGoLeft.contains(neighbour.left) && !canGoRight.contains(neighbour.right)
               || canOnlyGoLeft.contains(neighbour.left) && canOnlyGoBelow.contains(neighbour.below);
    }

    private boolean belowRightNeeded(NeighbourTiles neighbour) {
        return !canGoAbove.contains(neighbour.above) && canGoBelow.contains(neighbour.below)
               && !canGoLeft.contains(neighbour.left) && canGoRight.contains(neighbour.right)
               || canOnlyGoBelow.contains(neighbour.below) && canOnlyGoRight.contains((neighbour.right));
    }

    private boolean verticalNeeded(NeighbourTiles neighbour) {
        return canGoAbove.contains(neighbour.above) && canGoBelow.contains(neighbour.below)
               && !canGoLeft.contains(neighbour.left) && !canGoRight.contains(neighbour.right)
               || canOnlyGoAbove.contains(neighbour.above) && canOnlyGoBelow.contains(neighbour.below);
    }

    private boolean horizontalNeeded(NeighbourTiles neighbour) {
        return !canGoAbove.contains(neighbour.above) && !canGoBelow.contains(neighbour.below)
               && canGoLeft.contains(neighbour.left) && canGoRight.contains(neighbour.right)
               || canOnlyGoLeft.contains(neighbour.left) && canOnlyGoRight.contains(neighbour.right);
    }

    private NeighbourTiles getNeighbours(int rowIndex, int columnIndex) {
        Tile above = rowIndex == 0 ? OBSTRUCTION : board.get(rowIndex - 1).get(columnIndex);
        Tile below = rowIndex == board.size() - 1 ? OBSTRUCTION : board.get(rowIndex + 1).get(columnIndex);
        Tile left = columnIndex == 0 ? OBSTRUCTION : board.get(rowIndex).get(columnIndex - 1);
        Tile right = columnIndex == board.getFirst().size() - 1 ? OBSTRUCTION : board.get(rowIndex).get(columnIndex + 1);

        return new NeighbourTiles(above, right, below, left);
    }
}
