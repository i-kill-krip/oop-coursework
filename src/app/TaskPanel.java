package app;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;

public abstract class TaskPanel extends JPanel {
    private static final long serialVersionUID = 1L;

    protected final OutputArea output = new OutputArea();

    @SuppressWarnings("this-escape")
    protected TaskPanel() {
        super(new BorderLayout(8, 8));
        initPanel();
    }

    private final void initPanel() {
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        add(buildInputPanel(), BorderLayout.WEST);
        add(output, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton run = new JButton("Выполнить");
        run.addActionListener(e -> runTask());
        JButton clear = new JButton("Очистить вывод");
        clear.addActionListener(e -> output.clear());
        buttons.add(run);
        buttons.add(clear);
        add(buttons, BorderLayout.SOUTH);
    }

    protected abstract JPanel buildInputPanel();

    protected abstract void runTask();
}
