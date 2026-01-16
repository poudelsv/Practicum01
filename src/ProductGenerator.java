import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class ProductGenerator
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        ArrayList<String> products = new ArrayList<>();

        System.out.println("=== Product Generator ===");

        boolean addMore = true;

        while (addMore)
        {
            String id = SafeInput.getNonZeroLenString(in, "Enter Product ID (example: 000001)");
            String name = SafeInput.getNonZeroLenString(in, "Enter Product Name");
            String desc = SafeInput.getNonZeroLenString(in, "Enter Product Description");
            double cost = SafeInput.getDouble(in, "Enter Product Cost (example: 600.0)");

            String csvLine = String.format("%s, %s, %s, %.2f", id, name, desc, cost);
            products.add(csvLine);

            addMore = SafeInput.getYNConfirm(in, "Add another product?");
        }

        String fileName = SafeInput.getNonZeroLenString(in, "Enter output file name (example: ProductTestData.txt)");
        Path filePath = Paths.get(fileName);

        try (BufferedWriter writer = Files.newBufferedWriter(filePath))
        {
            for (String line : products)
            {
                writer.write(line);
                writer.newLine();
            }
            System.out.println("Saved " + products.size() + " products to: " + filePath.toAbsolutePath());
        }
        catch (IOException e)
        {
            System.out.println("ERROR saving file: " + e.getMessage());
        }
    }
}
