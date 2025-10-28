// Name: Muhammad Bilal ul Haq
// Course: Programming Fundamentals
// Assignment 5: Sales Data Analyzer using HashMap
// Teacher: Dr. Badar Sami
// University: UBIT, University of Karachi

import java.io.File;
import java.io.FileNotFoundException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;

public class SalesAnalyzer {

    public static void main(String[] args) {
        // HashMaps for different types of summaries
        HashMap<String, Double> regionSales = new HashMap<>();
        HashMap<String, Double> productSales = new HashMap<>();
        HashMap<String, Double> monthSales = new HashMap<>();
        HashMap<String, Double> daySales = new HashMap<>();

        double totalSales = 0.0;

        try {
            // Path to your text file (update if needed)
            File file = new File("G:\\EVE01Sales.txt");
            Scanner input = new Scanner(file);

            // Read header line and clean it
            String headerLine = input.nextLine();
            headerLine = headerLine.replace("\uFEFF", "").trim();

            // Auto menu generation from header
            String[] headers = headerLine.split("\\s+");
            System.out.println("=== Auto-Generated Menu ===");
            for (int i = 0; i < headers.length; i++) {
                System.out.println((i + 1) + ". " + headers[i]);
            }
            System.out.println();

            // Read all sales records
            while (input.hasNextLine()) {
                String line = input.nextLine().trim();
                if (line.isEmpty()) continue;

                // Split by tabs or multiple spaces
                String[] parts = line.split("\\s+");
                if (parts.length < 6) continue;

                String date = parts[0];
                String region = parts[1];
                String repID = parts[2]; // not used in total grouping now
                String product = parts[3] + (parts[4].matches("[A-D]") ? " " + parts[4] : "");

                int qtyIndex = parts.length - 2;
                int priceIndex = parts.length - 1;

                int qty = Integer.parseInt(parts[qtyIndex]);
                double price = Double.parseDouble(parts[priceIndex]);
                double amount = qty * price;
                totalSales += amount;

                // Add to each category
                regionSales.put(region, regionSales.getOrDefault(region, 0.0) + amount);
                productSales.put(product, productSales.getOrDefault(product, 0.0) + amount);

                String month = getMonthName(date);
                monthSales.put(month, monthSales.getOrDefault(month, 0.0) + amount);

                String day = getDayName(date);
                daySales.put(day, daySales.getOrDefault(day, 0.0) + amount);
            }

            input.close();

            // Display results
            System.out.println("=== TOTAL SALES AMOUNT ===");
            System.out.printf("Total: %.2f%n%n", totalSales);

            printMap("Region-wise Sales", regionSales);
            printMap("Product-wise Sales", productSales);
            printMap("Month-wise Sales", monthSales);
            printMap("Day-of-Week Sales", daySales);

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found!");
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // Helper method to print HashMap neatly
    public static void printMap(String title, HashMap<String, Double> map) {
        System.out.println("=== " + title + " ===");
        for (String key : map.keySet()) {
            System.out.printf("%-10s : %.2f%n", key, map.get(key));
        }
        System.out.println();
    }

    // Extract month name from date
    public static String getMonthName(String date) {
        try {
            Date d = new SimpleDateFormat("d-MMM-yyyy", Locale.ENGLISH).parse(date);
            return new SimpleDateFormat("MMM").format(d);
        } catch (ParseException e) {
            return "Unknown";
        }
    }

    // Extract day name from date
    public static String getDayName(String date) {
        try {
            Date d = new SimpleDateFormat("d-MMM-yyyy", Locale.ENGLISH).parse(date);
            return new SimpleDateFormat("EEEE").format(d);
        } catch (ParseException e) {
            return "Unknown";
        }
    }
}
