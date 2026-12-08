package dev.zooty.day7;

import java.awt.*;

public class OperablePoint extends Point {
    public OperablePoint(int x, int y) {
        super(x, y);
    }

    public OperablePoint addPoint(OperablePoint other) {
        return new OperablePoint(this.x + other.x, this.y + other.y);
    }

    public OperablePoint inBetween(OperablePoint other) {
        return new OperablePoint((this.x + other.x) / 2, (this.y + other.y) / 2);
    }

    public OperablePoint otherEdge(OperablePoint middlePoint) {
        return new OperablePoint(middlePoint.x * 2 - this.x, middlePoint.y * 2 - this.y);
    }

    public OperablePoint inverse() {
        return new OperablePoint(this.x * -1, this.y * -1);
    }
}
