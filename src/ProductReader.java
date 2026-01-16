import javax.swing.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ProductReader
{
    public static void main(String[] args)
    {
        System.out.println("=== Product Reader ===");

        Path chosenFile = chooseFile();
        if (chosenFile == null)
        {
            System.out.println("No file chosen. Exiting.");
            return;
        }

        System.out.printf("%-10s %-15s %-30s %10s%n", "ID#", "Name", "Description", "Cost");
        System.out.println("=========================================================================");

        try (BufferedReader reader = Files.newBufferedReader(chosenFile))
        {
            String line;

            while ((line = reader.readLine()) != null)
            {
                if (line.trim().isEmpty()) continue;

                String[] parts = line.split(",\\s*");
                if (parts.length != 4)
                {
                    System.out.println("Bad record (skipped): " + line);
                    continue;
                }

                String id = parts[0];
                String name = parts[1];
                String desc = parts[2];
                String cost = parts[3];

                System.out.printf("%-10s %-15s %-30s %10s%n", id, name, desc, cost);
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
        chooser.setDialogTitle("Choose a Product CSV file");

        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION)
        {
            return chooser.getSelectedFile().toPath();
        }
        return null;
    }
}
