import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

public class FileManager {

    // Save Portfolio to File
    public static void savePortfolio(Portfolio portfolio) {

        try {

            BufferedWriter writer = new BufferedWriter(
                    new FileWriter("data/portfolio.txt"));

            for (Map.Entry<String, Integer> entry :
                    portfolio.getHoldings().entrySet()) {

                writer.write(entry.getKey() + "," + entry.getValue());
                writer.newLine();
            }

            writer.close();

            System.out.println("\nPortfolio saved successfully.");

        } catch (IOException e) {

            System.out.println("Error saving portfolio.");
        }
    }
}