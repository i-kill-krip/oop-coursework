package app;

import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

import task2.Main;

public class Task2Panel extends TaskPanel {
    private static final long serialVersionUID = 1L;

    @Override
    protected JPanel buildInputPanel() {
        JPanel form = new JPanel(new GridLayout(0, 1, 6, 6));
        form.setBorder(BorderFactory.createTitledBorder("Входные данные"));
        form.add(new JLabel("Класс с аннотированными методами: task2.TaskWorker"));
        form.add(new JLabel("Аргументы создаёт reflection-фабрика task2.ArgumentFactory"));
        form.add(new JLabel("Ввод не требуется, нажмите «Выполнить»."));
        return form;
    }

    @Override
    protected void runTask() {
        output.println("Method invocatiuon using @InvokeCount via reflection");
        Main.run(output.printStream());
        output.println("");
    }
}
