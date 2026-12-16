package task1;

import java.io.PrintStream;

public class Walk implements MoveStrategy {
    private static final double TIME_PER_UNIT = 4.0;
    private static final int MANA_PER_UNIT = 0;

    private final PrintStream out;

    public Walk(PrintStream out) {
        this.out = out;
    }

    @Override
    public void execute(Point from, Point to) {
        out.println("Hero walks on foot from " + from + " to " + to);
    }

    @Override
    public double getTimeCost(Point from, Point to) {
        return from.distanceTo(to) * TIME_PER_UNIT;
    }

    @Override
    public int getManaCost(Point from, Point to) {
        return (int) Math.ceil(from.distanceTo(to) * MANA_PER_UNIT);
    }
}
