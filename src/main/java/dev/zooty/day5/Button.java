package dev.zooty.day5;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

public sealed interface Button extends Comparable<Button> {
    int press(int current);

    int getOrdering();

    @Override
    default int compareTo(Button o) {
        return Integer.compare(o.getOrdering(), this.getOrdering());
    }

    static Button ofString(String buttonString) {
        return switch (buttonString) {
            case String string when string.startsWith("*") ->
                    new MultiplyingButton(Integer.parseInt(string.substring(1)));
            case String string when string.startsWith("/") -> new DividingButton(Integer.parseInt(string.substring(1)));
            case String string when string.contains("->") -> {
                String[] split = string.split("->");
                yield new ReplacingButton(split[0].trim(), split[1].trim());
            }
            case "bksp" -> new BackspaceButton();
            case "oct" -> new OctalButton();
            default -> new AppendingButton(buttonString);
        };
    }

    @RequiredArgsConstructor
    final class AppendingButton implements Button {
        private final String value;
        @Getter
        private final int ordering = 4;

        @Override
        public int press(int current) {
            return Integer.parseInt(current + value);
        }
    }

    @RequiredArgsConstructor
    final class MultiplyingButton implements Button {
        private final int value;
        @Getter
        private final int ordering = 5;

        @Override
        public int press(int current) {
            return current * value;
        }
    }

    @RequiredArgsConstructor
    final class DividingButton implements Button {
        private final int value;
        @Getter
        private final int ordering = 0;

        @Override
        public int press(int current) {
            return current / value;
        }
    }

    @RequiredArgsConstructor
    final class ReplacingButton implements Button {
        private final String from;
        private final String to;
        @Getter
        private final int ordering = 2;

        @Override
        public int press(int current) {
            return Integer.parseInt(String.valueOf(current).replaceAll(from, to));
        }
    }

    final class OctalButton implements Button {
        @Getter
        private final int ordering = 3;

        @Override
        public int press(int current) {
            return Integer.parseInt(Integer.toOctalString(current));
        }
    }

    final class BackspaceButton implements Button {
        @Getter
        private final int ordering = 1;

        @Override
        public int press(int current) {
            return current / 10;
        }
    }
}

