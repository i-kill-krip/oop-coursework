package task1;

public interface MoveStrategy {
    void execute(Point from, Point to);

    double getTimeCost(Point from, Point to);

    int getManaCost(Point from, Point to);
}
