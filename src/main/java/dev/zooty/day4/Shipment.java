package dev.zooty.day4;

import java.io.BufferedReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.IntStream;

public class Shipment {
    private final List<List<Barcode>> barcodes;

    public Shipment(BufferedReader reader) {
        barcodes = reader.lines()
                .map(line -> line
                        .chars()
                        .mapToObj(character -> Barcode.ofCharacter((char) character))
                        .toList())
                .toList();
    }

    public int smallestInstructionsForBarcodeList() {
        return barcodes.stream()
                .mapToInt(this::shortestSequence)
                .sum();
    }

    public int smallestInstructionForBigBarcode() {
        return shortestSequence(barcodes.stream()
                .flatMap(Collection::stream)
                .toList());
    }

    private int shortestSequence(List<Barcode> barcodes) {
        return IntStream.range(1, barcodes.size() + 1)
                .filter(tryLength -> tryPattern(barcodes, tryLength))
                .findFirst()
                .orElseThrow();
    }

    private boolean tryPattern(List<Barcode> barcodes, int tryLength) {
        var test = new ArrayList<>(barcodes.stream().limit(tryLength).toList());
        for (var i = 0; i < barcodes.size(); i++) {
            var testBarcode = test.get(i % test.size());
            if (testBarcode == barcodes.get(i) || barcodes.get(i) == Barcode.UNKNOWN) {
                continue;
            }
            if (testBarcode == Barcode.UNKNOWN) {
                test.set(i % test.size(), barcodes.get(i));
            } else {
                return false;
            }
        }
        return true;
    }
}
