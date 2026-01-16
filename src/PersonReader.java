import javax.swing.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class PersonReader
{
    public static void main(String[] args)
    {
        System.out.println("=== Person Reader ===");

        Path chosenFile = chooseFile();
        if (chosenFile == null)
        {
            System.out.println("No file chosen. Exiting.");
            return;
        }

        System.out.printf("%-10s %-15s %-15s %-8s %6s%n", "ID#", "Firstname", "Lastname", "Title", "YOB");
        System.out.println("===============================================================");

        try (BufferedReader reader = Files.newBufferedReader(chosenFile))
        {
            String line;

            while ((line = reader.readLine()) != null)
            {
                if (line.trim().isEmpty()) continue;


                String[] parts = line.split(",\\s*");


                if (parts.length != 5)
                {
                    System.out.println("Bad record (skipped): " + line);
                    continue;
                }

                String id = parts[0];
                String first = parts[1];
                String last = parts[2];
                String title = parts[3];
                String yob = parts[4];


                System.out.printf("%-10s %-15s %-15s %-8s %6s%n", id, first, last, title, yob);
            }
        }
        catch (IOException e)
        {
            System.out.println("ERROR reading file: " + e.getMessage());
        }
    }

    private static Path chooseFile()
    {
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Choose a Person CSV file");

        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION)
        {
            return chooser.getSelectedFile().toPath();
        }
        return null;
    }
}
