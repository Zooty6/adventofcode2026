package dev.zooty.day3;

import java.io.BufferedReader;
import java.util.List;
import java.util.stream.IntStream;

import static dev.zooty.day3.Sector.TREE;

public class Forest {
    private final List<List<Sector>> forestMap;

    public Forest(BufferedReader reader) {
        forestMap = reader.lines()
                .map(line -> line.chars()
                        .mapToObj(character -> Sector.ofCharacter((char) character))
                        .toList())
                .toList();
    }

    public int getSquareNumber() {
        return IntStream.range(0, forestMap.size() - 1)
                .map(rowIndex -> IntStream.range(0, forestMap.get(rowIndex).size() - 1)
                        .map(columnIndex -> getSquareNumber(rowIndex, columnIndex))
                        .sum())
                .sum();
    }

    private int getSquareNumber(int rowIndex, int columnIndex) {
        var sectorRow = forestMap.get(rowIndex);
        var sector = sectorRow.get(columnIndex);
        return switch (sector) {
            case GROUND -> 0;
            case TREE -> IntStream.range(columnIndex + 1, sectorRow.size())
                    .filter(cornerIndex -> cornerIndex < sectorRow.size()
                            && rowIndex + cornerIndex - columnIndex < forestMap.size())
                    .filter(cornerIndex -> sectorRow.get(cornerIndex) == TREE)
                    .map(cornerIndex -> (forestMap.get(rowIndex + cornerIndex - columnIndex).get(columnIndex) == TREE
                            && forestMap.get(rowIndex + cornerIndex - columnIndex).get(cornerIndex) == TREE) ? 1 : 0)
                    .sum();
        };
    }
}
