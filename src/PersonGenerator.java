import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class PersonGenerator
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        ArrayList<String> people = new ArrayList<>();

        System.out.println("-- Person Generator --");

        boolean addMore = true;

        while (addMore)
        {

            String id = SafeInput.getNonZeroLenString(in, "Enter ID: ");
            String first = SafeInput.getNonZeroLenString(in, "Enter First Name: ");
            String last = SafeInput.getNonZeroLenString(in, "Enter Last Name: ");
            String title = SafeInput.getNonZeroLenString(in, "Enter Title: ");
            int yob = SafeInput.getInt(in, "Enter Year of Birth: ");

            String csvLine = String.format("%s, %s, %s, %s, %d", id, first, last, title, yob);

            people.add(csvLine);

            addMore = SafeInput.getYNConfirm(in, "Add another person?");
        }

        String fileName = SafeInput.getNonZeroLenString(in, "Enter output file name (example: PersonTestData.txt)");
        Path filePath = Paths.get(fileName);

        try (BufferedWriter writer = Files.newBufferedWriter(filePath))
        {
            for (String line : people)
            {
                writer.write(line);
                writer.newLine();
            }

            System.out.println("Saved " + people.size() + " people to: " + filePath.toAbsolutePath());
        }
        catch (IOException e)
        {
            System.out.println("ERROR saving file: " + e.getMessage());
        }
    }
}
