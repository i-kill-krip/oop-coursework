package app;

import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import task4.StreamUtils;

public class Task4Panel extends TaskPanel {
    private static final long serialVersionUID = 1L;

    private JTextField averageField;
    private JTextField upperField;
    private JTextField squaresField;
    private JTextField lastField;
    private JTextField evenField;
    private JTextField mapField;

    @Override
    protected JPanel buildInputPanel() {
        averageField = new JTextField("1, 2, 3, 4, 5", 16);
        upperField = new JTextField("hello, world, test", 16);
        squaresField = new JTextField("1, 2, 3, 2, 4", 16);
        lastField = new JTextField("10, 20, 30", 16);
        evenField = new JTextField("1, 2, 3, 4, 5, 6", 16);
        mapField = new JTextField("abc, def, apple", 16);

        JPanel form = new JPanel(new GridLayout(0, 2, 6, 6));
        form.setBorder(BorderFactory.createTitledBorder("Входные данные (через запятую)"));
        form.add(new JLabel("average - числа:"));
        form.add(averageField);
        form.add(new JLabel("uppercaseWithPrefix - строки:"));
        form.add(upperField);
        form.add(new JLabel("squaresOfUnique - числа:"));
        form.add(squaresField);
        form.add(new JLabel("lastElement - числа:"));
        form.add(lastField);
        form.add(new JLabel("sumOfEven - числа:"));
        form.add(evenField);
        form.add(new JLabel("firstCharToRest - строки:"));
        form.add(mapField);
        return form;
    }

    @Override
    protected void runTask() {
        List<Integer> numbers = parseIntList(averageField.getText());
        output.println("1. average(" + numbers + ") = " + StreamUtils.average(numbers));

        List<String> words = parseStringList(upperField.getText());
        output.println("2. uppercaseWithPrefix(" + words + ") = " + StreamUtils.uppercaseWithPrefix(words));

        List<Integer> uniqueSource = parseIntList(squaresField.getText());
        output.println("3. squaresOfUnique(" + uniqueSource + ") = " + StreamUtils.squaresOfUnique(uniqueSource));

        List<Integer> lastSource = parseIntList(lastField.getText());
        try {
            output.println("4. lastElement(" + lastSource + ") = " + StreamUtils.lastElement(lastSource));
        } catch (java.util.NoSuchElementException e) {
            output.println("4. lastElement(" + lastSource + ") -> " + e);
        }

        int[] array = parseIntList(evenField.getText()).stream().mapToInt(Integer::intValue).toArray();
        output.println("5. sumOfEven(" + Arrays.toString(array) + ") = " + StreamUtils.sumOfEven(array));

        List<String> mapSource = parseStringList(mapField.getText());
        output.println("6. firstCharToRest(" + mapSource + ") = " + StreamUtils.firstCharToRest(mapSource));
        output.println("");
    }

    private List<Integer> parseIntList(String text) {
        List<Integer> values = new ArrayList<>();
        for (String part : text.split(",")) {
            String trimmed = part.trim();
            if (trimmed.isEmpty()) {
                continue;
            }
            try {
                values.add(Integer.parseInt(trimmed));
            } catch (NumberFormatException e) {
                output.println("Skipping «" + trimmed + "»: integer expected");
            }
        }
        return values;
    }

    private List<String> parseStringList(String text) {
        List<String> values = new ArrayList<>();
        for (String part : text.split(",")) {
            if (!part.isBlank()) {
                values.add(part.trim());
            }
        }
        return values;
    }
}
