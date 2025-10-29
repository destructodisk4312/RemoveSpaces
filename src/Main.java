import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String inputFileName = "sample.txt";
        String outputFileName = "no_spaces.txt";

        try {
            File inputFile = new File(inputFileName);
            Scanner reader = new Scanner(inputFile);
            StringBuilder content = new StringBuilder();

            // Read the file line by line and remove all spaces
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                line = line.replace(" ", ""); // removes spaces
                content.append(line).append("\n");
            }
            reader.close();

            // Write cleaned content to a new file
            FileWriter writer = new FileWriter(outputFileName);
            writer.write(content.toString());
            writer.close();

            // Display the modified sentence(s) on the console
            System.out.println("All spaces have been removed and saved to " + outputFileName);
            System.out.println("\nHere is the text without spaces:\n");
            System.out.println(content.toString());

        } catch (IOException e) {
            System.out.println("An error occurred while processing the file.");
            e.printStackTrace();
        }
    }
}
