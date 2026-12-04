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

    public int getSquareNumber(boolean allowRotated) {
        return IntStream.range(0, forestMap.size() - 1)
                .map(rowIndex -> IntStream.range(0, forestMap.get(rowIndex).size() - 1)
                        .map(columnIndex -> getSquareNumber(rowIndex, columnIndex, allowRotated))
                        .sum())
                .sum();
    }

    private int getSquareNumber(int rowIndex, int columnIndex, boolean allowRotated) {
        var sectorRow = forestMap.get(rowIndex);
        var sector = sectorRow.get(columnIndex);
        return switch (sector) {
            case GROUND -> 0;
            case TREE -> allowRotated ? getSquareNumberWithRotation(rowIndex, columnIndex, sectorRow)
                    : getSquareNumberWithoutRotation(rowIndex, columnIndex, sectorRow);
        };
    }

    private int getSquareNumberWithoutRotation(int rowIndex, int columnIndex, List<Sector> sectorRow) {
        return IntStream.range(columnIndex + 1, sectorRow.size())
                .filter(cornerIndex -> sectorRow.get(cornerIndex) == TREE)
                .filter(cornerIndex -> rowIndex + cornerIndex - columnIndex < forestMap.size())
                .map(cornerIndex -> forestMap.get(rowIndex + cornerIndex - columnIndex).get(columnIndex) == TREE
                                     && forestMap.get(rowIndex + cornerIndex - columnIndex).get(cornerIndex) == TREE ? 1 : 0)
                .sum();
    }

    private int getSquareNumberWithRotation(int topLeftRowIndex, int topLeftColumnIndex, List<Sector> sectorRow) {
        return IntStream.range(topLeftColumnIndex + 1, sectorRow.size())
                .map(topRightColumnIndex -> IntStream.range(topLeftRowIndex, forestMap.size())
                        .filter(topRightRowIndex -> forestMap.get(topRightRowIndex).get(topRightColumnIndex) == TREE)
                        .filter(topRightRowIndex -> topRightColumnIndex - topLeftColumnIndex + topRightRowIndex < forestMap.size())
                        .filter(topRightRowIndex -> topLeftColumnIndex - topRightRowIndex + topLeftRowIndex >= 0)
                        .map(topRightRowIndex -> forestMap
                                                         .get(topLeftRowIndex + topRightColumnIndex - topLeftColumnIndex)
                                                         .get(topLeftColumnIndex - topRightRowIndex + topLeftRowIndex) == TREE
                                                 && forestMap
                                                            .get(topRightColumnIndex - topLeftColumnIndex + topRightRowIndex)
                                                            .get(topLeftRowIndex + topRightColumnIndex - topRightRowIndex) == TREE
                                ? 1 : 0)
                        .sum())
                .sum();
    }
}
