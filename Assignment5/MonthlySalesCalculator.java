// Name: Muhammad Bilal ul Haq
// Course: Programming Fundamentals
// Assignment 5: Monthly Sales using HashMap
// Teacher: Dr. Badar Sami
// University: UBIT, University of Karachi

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

public class MonthlySalesCalculator {

    public static void main(String[] args) {
        HashMap<String, Double> monthlySales = new HashMap<>();

        try {
            File file = new File("G:\\EVE01Sales.txt");
            Scanner input = new Scanner(file);

            // Skip header line
            if (input.hasNextLine()) {
                input.nextLine();
            }

            while (input.hasNextLine()) {
                String line = input.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split("\\s+");
                if (parts.length < 7) continue; // skip bad lines

                String date = parts[0];
                String month = getMonthName(date);

                // Combine product name correctly
                // Example: "Product" + " " + "D"
                String productName = parts[3] + " " + parts[4];

                // Now quantity is at index 5 and price at index 6
                int qty = Integer.parseInt(parts[5]);
                double price = Double.parseDouble(parts[6]);

                double total = qty * price;

                // Add total to that month
                monthlySales.put(month, monthlySales.getOrDefault(month, 0.0) + total);
            }

            input.close();

            System.out.println("=== Monthly Sales Summary ===");
            for (String month : monthlySales.keySet()) {
                System.out.printf("%-10s : %.2f%n", month, monthlySales.get(month));
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error: File not found!");
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    // Helper to extract month from date like 17-Jun-2019 → Jun
    public static String getMonthName(String date) {
        String[] parts = date.split("[-/]");
        if (parts.length >= 2) return parts[1];
        return "Unknown";
    }
}
