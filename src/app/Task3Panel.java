package app;

import java.awt.Dimension;
import java.awt.GridLayout;
import java.nio.file.Files;
import java.nio.file.Path;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.filechooser.FileNameExtensionFilter;

import task3.Main;

public class Task3Panel extends TaskPanel {
    private static final long serialVersionUID = 1L;

    private JTextField dictionaryField;
    private JTextField textFileField;
    private JTextArea manualText;

    @Override
    protected JPanel buildInputPanel() {
        dictionaryField = new JTextField(defaultDictionaryPath(), 22);
        textFileField = new JTextField("", 22);
        manualText = new JTextArea("hello world", 4, 24);

        JPanel form = new JPanel(new GridLayout(0, 1, 6, 6));
        form.setBorder(BorderFactory.createTitledBorder("Входные данные"));

        JPanel dictionaryRow = new JPanel(new GridLayout(1, 2, 4, 0));
        dictionaryRow.add(dictionaryField);
        JButton dictionaryButton = new JButton("Файл словаря...");
        dictionaryButton.addActionListener(e -> chooseFile(dictionaryField, "Открыть словарь"));
        dictionaryRow.add(dictionaryButton);
        form.add(new JLabel("Словарь (word | translation, UTF-8):"));
        form.add(dictionaryRow);

        JPanel textFileRow = new JPanel(new GridLayout(1, 2, 4, 0));
        textFileRow.add(textFileField);
        JButton textFileButton = new JButton("Файл текста...");
        textFileButton.addActionListener(e -> chooseFile(textFileField, "Открыть текст"));
        textFileRow.add(textFileButton);
        form.add(new JLabel("Текст для перевода (файл, необязательно):"));
        form.add(textFileRow);

        manualText.setLineWrap(true);
        manualText.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(manualText);
        scroll.setPreferredSize(new Dimension(220, 90));
        form.add(new JLabel("Либо введите текст вручную:"));
        form.add(scroll);

        return form;
    }

    @Override
    protected void runTask() {
        String text = manualText.getText().trim();
        String file = textFileField.getText().trim();
        if (!file.isEmpty()) {
            try {
                text = java.nio.file.Files.readString(java.nio.file.Path.of(file));
                output.println("Using text from file: " + file);
            } catch (java.io.IOException e) {
                output.println("Couldn't read file " + file + ": " + e.getMessage());
                return;
            }
        }

        Main.run(output.printStream(), dictionaryField.getText().trim(), text);
        output.println("");
    }

    private void chooseFile(JTextField target, String title) {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle(title);
        chooser.setFileFilter(new FileNameExtensionFilter("Текстовые файлы (*.txt, *.dict)", "txt", "dict"));
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            target.setText(chooser.getSelectedFile().getPath());
        }
    }

    private static String defaultDictionaryPath() {
        for (String candidate : new String[] {"data/dictionary.txt", "dictionary.txt"}) {
            Path path = Path.of(candidate);
            if (Files.exists(path)) {
                return path.toAbsolutePath().toString();
            }
        }
        return Path.of("data", "dictionary.txt").toAbsolutePath().toString();
    }
}
