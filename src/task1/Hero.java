package task1;

import java.io.PrintStream;

public class Hero {
    private MoveStrategy currentStrategy;
    private int mana;
    private double totalTime;

    private final PrintStream out;

    public Hero(MoveStrategy initialStrategy, int mana, PrintStream out) {
        this.currentStrategy = initialStrategy;
        this.mana = mana;
        this.totalTime = 0;
        this.out = out;
    }

    public boolean move(Point from, Point to) {
        out.println("Hero moves from " + from + " to " + to + " by: " + currentStrategy.getClass().getSimpleName());

        int manaNeeded = currentStrategy.getManaCost(from, to);
        if (manaNeeded > mana) {
            out.println("Not enough mana: " + manaNeeded + " needed, only " + mana + " left");
            return false;
        }

        currentStrategy.execute(from, to);

        double timeNeeded = currentStrategy.getTimeCost(from, to);
        mana -= manaNeeded;
        totalTime += timeNeeded;

        out.printf("Cost: %.1f time units and %d mana. Total time: %.1f, mana left: %d%n", timeNeeded, manaNeeded, totalTime, mana);
        return true;
    }

    public void setMoveStrategy(MoveStrategy newStrategy) {
        this.currentStrategy = newStrategy;
        out.println("Hero movement strategy changed to: " + newStrategy.getClass().getSimpleName());
    }

    public void restoreMana(int amount) {
        mana += amount;
        out.println("Hero restores " + amount + " mana, now: " + mana);
    }

    public MoveStrategy getCurrentStrategy() {
        return currentStrategy;
    }

    public int getMana() {
        return mana;
    }

    public double getTotalTime() {
        return totalTime;
    }
}
