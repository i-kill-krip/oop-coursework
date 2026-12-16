package task1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Point current = new Point(0, 0);
        Hero hero = new Hero(new Walk(System.out), 100, System.out);
        System.out.println("Hero starts at " + current + ", mana: " + hero.getMana());

        boolean running = true;
        while (running) {
            int choice = readInt(scanner, "Move method: 1 - walk, 2 - ride a horse, 3 - fly, 4 - teleport\n"
                    + "5 - restore 50 mana, 0 - exit\nChoice: ");

            switch (choice) {
                case 1 -> hero.setMoveStrategy(new Walk(System.out));
                case 2 -> hero.setMoveStrategy(new RideHorse(System.out));
                case 3 -> hero.setMoveStrategy(new Fly(System.out));
                case 4 -> hero.setMoveStrategy(new Teleport(System.out));
                case 5 -> hero.restoreMana(50);
                case 0 -> running = false;
                default -> System.out.println("Unknown method: " + choice);
            }

            Point destination = new Point(readInt(scanner, "Destination x: "), readInt(scanner, "Destination y: "));
            if (hero.move(current, destination)) {
                current = destination;
            }
            System.out.println("Hero is now at " + current);
        }

        System.out.printf("Total movement time: %.1f time units, mana left: %d%n", hero.getTotalTime(), hero.getMana());
        scanner.close();
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            }
            System.out.println("An integer is expected, but got: " + scanner.next());
        }
    }
}
