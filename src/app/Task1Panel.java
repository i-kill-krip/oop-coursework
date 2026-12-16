package app;

import java.awt.GridLayout;
import java.io.PrintStream;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JTextField;

import task1.Fly;
import task1.Hero;
import task1.MoveStrategy;
import task1.Point;
import task1.RideHorse;
import task1.Teleport;
import task1.Walk;

public class Task1Panel extends TaskPanel {
    private static final long serialVersionUID = 1L;

    private static final String[] STRATEGIES = {"Walk", "RideHorse", "Fly", "Teleport"};

    private JTextField manaField;
    private JTextField restoreField;
    private JTextField xField;
    private JTextField yField;
    private JComboBox<String> strategyBox;

    private transient PrintStream out;
    private transient Hero hero;
    private transient Point current = new Point(0, 0);

    @Override
    protected JPanel buildInputPanel() {
        manaField = new JTextField("100", 8);
        restoreField = new JTextField("50", 8);
        xField = new JTextField("3", 8);
        yField = new JTextField("4", 8);
        strategyBox = new JComboBox<>(STRATEGIES);

        JPanel form = new JPanel(new GridLayout(0, 2, 6, 6));
        form.setBorder(BorderFactory.createTitledBorder("Входные данные"));
        form.add(new javax.swing.JLabel("Мана героя при старте:"));
        form.add(manaField);
        form.add(new javax.swing.JLabel("Способ перемещения:"));
        form.add(strategyBox);
        form.add(new javax.swing.JLabel("Целевая точка X:"));
        form.add(xField);
        form.add(new javax.swing.JLabel("Целевая точка Y:"));
        form.add(yField);
        form.add(new javax.swing.JLabel("Восстановить мани (0 - не восстанавливать):"));
        form.add(restoreField);
        return form;
    }

    @Override
    protected void runTask() {
        out = output.printStream();

        if (hero == null) {
            startGame();
        }

        int restore = readInt(restoreField, "восстановление маны", 0);
        if (restore > 0) {
            hero.restoreMana(restore);
        }

        hero.setMoveStrategy(createStrategy(strategyBox.getSelectedIndex()));

        int x = readInt(xField, "X", 0);
        int y = readInt(yField, "Y", 0);
        Point destination = new Point(x, y);

        output.println("--- Move " + current + " -> " + destination);
        if (hero.move(current, destination)) {
            current = destination;
        }
        output.println("Hero is now at " + current);
        output.printf("Total movement time: %.1f time units, mana left: %d%n%n", hero.getTotalTime(), hero.getMana());
    }

    private void startGame() {
        int mana = readInt(manaField, "стартовая мана", 100);
        current = new Point(0, 0);
        hero = new Hero(createStrategy(strategyBox.getSelectedIndex()), mana, out);
        output.println("Hero starts at " + current + ", mana: " + hero.getMana());
    }

    private MoveStrategy createStrategy(int index) {
        return switch (index) {
            case 1 -> new RideHorse(out);
            case 2 -> new Fly(out);
            case 3 -> new Teleport(out);
            default -> new Walk(out);
        };
    }

    private int readInt(JTextField field, String name, int fallback) {
        try {
            return Integer.parseInt(field.getText().trim());
        } catch (NumberFormatException e) {
            output.println("Expected integer for «" + name + "» field. Using " + fallback);
            return fallback;
        }
    }
}
