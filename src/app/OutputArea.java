package app;

import java.awt.BorderLayout;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;

public final class OutputArea extends JPanel {
    private static final long serialVersionUID = 1L;

    private final JTextArea area = new JTextArea();

    public OutputArea() {
        super(new BorderLayout());
        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        add(new JScrollPane(area));
    }

    public JTextArea getTextArea() {
        return area;
    }

    public void printf(String format, Object... values) {
        println(String.format(format, values));
    }

    public void println(String line) {
        SwingUtilities.invokeLater(() -> {
            area.append(line);
            area.append(System.lineSeparator());
            area.setCaretPosition(area.getDocument().getLength());
        });
    }

    public void clear() {
        area.setText("");
    }

    public PrintStream printStream() {
        return new PrintStream(new OutputStream() {
            private final ByteArrayOutputStream bytes = new ByteArrayOutputStream();

            @Override
            public void write(int b) {
                if (b == '\n') {
                    String text = bytes.toString(StandardCharsets.UTF_8);
                    bytes.reset();
                    println(text.endsWith("\r") ? text.substring(0, text.length() - 1) : text);
                } else {
                    bytes.write(b);
                }
            }
        }, true, StandardCharsets.UTF_8);
    }
}
