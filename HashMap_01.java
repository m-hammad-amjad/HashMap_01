import java.io.File;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Scanner;

public class HashMap_01 {
    public static void main(String[] args) throws Exception {

        // HashMap to store: Product -> Total Amount
        HashMap<String, Integer> salesMap = new HashMap<>();

        // Read the file
        File file = new File("C:\\Users\\ARComputers\\OneDrive\\Desktop\\ECOM_DATASHEET.txt");
        Scanner sc = new Scanner(file);

        // Skip header line
        if (sc.hasNextLine()) sc.nextLine();

        // Read each row
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split("\\s+");

            // Extract Region, Product Name (2 words), and Amount
            String region  = parts[6];               // e.g. "North"
            String product = parts[7] + " " + parts[8]; // e.g. "Product A"
            int    amount  = Integer.parseInt(parts[9]);

            // Store: "Region-Product" -> total sales
            String key = region + " | " + product;
            salesMap.put(key, salesMap.getOrDefault(key, 0) + amount);
        }
        sc.close();

        // --- Display current totals ---
        System.out.println("===== Sales Summary =====");
        for (String key : salesMap.keySet()) {
            System.out.println(key + " -> Rs." + salesMap.get(key));
        }

        // --- Update: add a new entry manually ---
        String newKey = "South | Product E";
        salesMap.put(newKey, salesMap.getOrDefault(newKey, 0) + 50);
        System.out.println("\n[Updated] " + newKey + " added with Rs.50");

        // --- Delete an entry ---
        String removeKey = "North | Product D";
        if (salesMap.containsKey(removeKey)) {
            salesMap.remove(removeKey);
            System.out.println("[Deleted] " + removeKey + " removed from map");
        }

        // --- Write final result to new file ---
        PrintWriter pw = new PrintWriter(new File("SALES_SUMMARY.txt"));
        pw.println("Region & Product         | Total Sales");
        pw.println("-----------------------------------------");
        for (String key : salesMap.keySet()) {
            pw.println(key + " -> Rs." + salesMap.get(key));
        }
        pw.close();

        System.out.println("\nFile 'SALES_SUMMARY.txt' saved successfully!");
    }
}