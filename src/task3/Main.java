package task3;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {

    private static final String DEFAULT_DICTIONARY = "dictionary.txt";

    public static void main(String[] args) {
        String filePath = args.length > 0 ? args[0] : DEFAULT_DICTIONARY;

        try (Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)) {
            System.out.println("Enter the text to translate (empty input to exit):");
            String text = scanner.hasNextLine() ? scanner.nextLine() : "";
            run(System.out, filePath, text);
        }
    }

    public static void run(PrintStream out, String dictionaryPath, String text) {
        if (text == null || text.trim().isEmpty()) {
            out.println("Empty input, nothing to translate");
            return;
        }

        Dictionary dictionary = new Dictionary();
        try {
            dictionary.load(dictionaryPath);
        } catch (FileReadException e) {
            out.println("File read error: " + e.getMessage());
            return;
        } catch (InvalidFileFormatException e) {
            out.println("Invalid dictionary format: " + e.getMessage());
            return;
        }

        out.println("Dictionary: " + dictionaryPath + ", loaded entries: " + dictionary.size());
        out.println("Source text: " + text);
        out.println("Translation: " + new Translator(dictionary).translate(text));
    }
}
