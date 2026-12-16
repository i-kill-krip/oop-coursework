package app;

import java.awt.BorderLayout;
import java.awt.CardLayout;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;

public final class Main {

    private static final String[] TASK_NAMES = {
            "Задание 1. Герой и стратегии перемещения",
            "Задание 2. Аннотации и reflection",
            "Задание 3. Словарь и перевод",
            "Задание 4. Работа со стримами",
    };

    private final CardLayout cards = new CardLayout();
    private final JPanel content = new JPanel(cards);
    private final JFrame frame = new JFrame("Курсовая работа");

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().buildAndShow());
    }

    private void buildAndShow() {
        JList<String> taskList = new JList<>(TASK_NAMES);
        taskList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taskList.setSelectedIndex(0);
        taskList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showSelected(taskList.getSelectedIndex());
            }
        });

        JPanel menu = new JPanel(new BorderLayout());
        menu.setBorder(BorderFactory.createTitledBorder("Приложения"));
        menu.add(new JScrollPane(taskList), BorderLayout.CENTER);

        content.add(new Task1Panel(), "task1");
        content.add(new Task2Panel(), "task2");
        content.add(new Task3Panel(), "task3");
        content.add(new Task4Panel(), "task4");

        frame.getContentPane().add(menu, BorderLayout.WEST);
        frame.getContentPane().add(content, BorderLayout.CENTER);
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setSize(1100, 620);
        frame.setLocationRelativeTo(null);
        showSelected(0);
        frame.setVisible(true);
    }

    private void showSelected(int index) {
        if (index >= 0) {
            cards.show(content, "task" + (index + 1));
        }
    }
}
