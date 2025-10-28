// Name: Muhammad Bilal ul Haq
// Course: Programming Fundamentals
// Assignment: Calendar Program
// Teacher: Dr. Badar Sami
// University: UBIT, University of Karachi

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Scanner;

public class Calendar{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take year and month input from user
        System.out.print("Enter year (e.g., 2026): ");
        int year = sc.nextInt();

        System.out.print("Enter month (1-12): ");
        int month = sc.nextInt();

        // Create LocalDate for the first day of the given month
        LocalDate date = LocalDate.of(year, month, 1);
        int lengthOfMonth = date.lengthOfMonth(); // how many days in this month
        DayOfWeek startDay = date.getDayOfWeek(); // first day (e.g., MONDAY, TUESDAY)

        System.out.println("\nCalendar for the month of " + date.getMonth() + ", " + year);
        System.out.println("Su  Mo  Tu  We  Th  Fr  Sa");

        // Calculate spaces before the first day
        int dayValue = startDay.getValue(); // MON=1 ... SUN=7
        int spaces = dayValue % 7; // adjust so Sunday is 0

        // Print initial spaces
        for (int i = 0; i < spaces; i++) {
            System.out.print("    ");
        }

        // Print all days of the month
        for (int day = 1; day <= lengthOfMonth; day++) {
            System.out.printf("%2d  ", day);
            if ((day + spaces) % 7 == 0) {
                System.out.println();
            }
        }

        System.out.println();
        sc.close();
    }
}
