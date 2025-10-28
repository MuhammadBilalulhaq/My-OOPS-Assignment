// Name: Muhammad Bilal ul Haq
// Course: Programming Fundamentals
// Assignment 4: Hamming Code using ArrayList
// Teacher: Dr. Badar Sami
// University: UBIT, University of Karachi

import java.util.ArrayList;
import java.util.Scanner;

public class HammingCodeArrayList {

    // This method checks if a number is a power of 2 (like 1, 2, 4, 8, ...)
    static boolean isPowerOfTwo(int x) {
        // A number is a power of 2 if only one bit is set in its binary form
        return (x & (x - 1)) == 0;
    }

    // This method finds how many parity bits are required for a given message
    static int findParityCount(int m) {
        int r = 0;
        // Formula: keep increasing r until 2^r >= m + r + 1
        while (Math.pow(2, r) < (m + r + 1)) {
            r++;
        }
        return r;
    }

    // This method calculates all parity bits (H1, H2, H3, ...) using nested loops
    static void calculateParity(ArrayList<Integer> bits, int parityType) {
        int n = bits.size();

        // Outer loop: go through each bit position
        for (int i = 0; i < n; i++) {

            // If the position is a power of 2, it’s a parity bit position
            if (isPowerOfTwo(i + 1)) {

                int parity = 0; // store parity result

                // Inner loop: check all bits that this parity bit covers
                for (int j = i; j < n; j++) {

                    // Use bitwise AND to find which bits are checked by this parity
                    if (((j + 1) & (i + 1)) != 0) {
                        // XOR operation to calculate parity
                        parity = parity ^ bits.get(j);
                    }
                }

                // Apply EVEN or ODD parity scheme
                if (parityType == 1) { // 1 means ODD parity
                    bits.set(i, (parity == 0) ? 1 : 0);
                } else { // 0 means EVEN parity
                    bits.set(i, parity);
                }
            }
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Hamming Code using ArrayList ===");
        System.out.print("Enter binary message (example: 1011): ");
        String msg = sc.nextLine();

        System.out.print("Enter parity type (0 = EVEN, 1 = ODD): ");
        int parityType = sc.nextInt();

        // Step 1: Get message length
        int m = msg.length();

        // Step 2: Find number of parity bits required
        int r = findParityCount(m);

        // Step 3: Total bits = message bits + parity bits
        int total = m + r;

        // Step 4: Create an ArrayList to hold all bits
        ArrayList<Integer> bits = new ArrayList<>();

        // Step 5: Insert message bits (skip positions 1, 2, 4, 8... for parity)
        for (int i = total - 1, j = m - 1; i >= 0; i--) {
            if (isPowerOfTwo(i + 1)) {
                // For parity bit position, insert a 0 (temporary placeholder)
                bits.add(0, 0);
            } else {
                // For message bit position, insert the actual bit
                bits.add(0, msg.charAt(j--) - '0');
            }
        }

        // Step 6: Calculate and set all parity bits
        calculateParity(bits, parityType);

        // Step 7: Display the final Hamming Code
        System.out.print("\nGenerated Hamming Code: ");
        for (int bit : bits) {
            System.out.print(bit);
        }

        System.out.println();
        sc.close();
    }
}
