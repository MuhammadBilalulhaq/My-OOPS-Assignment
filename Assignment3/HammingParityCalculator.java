import java.util.Scanner;

public class HammingParityCalculator {

    // Method to calculate how many parity bits are needed
    static int getParityCount(int m) {
        int r = 0;
        while (Math.pow(2, r) < (m + r + 1)) r++;
        return r;
    }

    // Method to calculate all parity bits
    static void calculateParity(int[] data, int parityType) {
        int n = data.length;

        // Loop through each parity bit position (1, 2, 4, 8, ...)
        for (int i = 0; i < n; i++) {
            if (isPowerOfTwo(i + 1)) {
                int parity = 0;
                for (int j = i; j < n; j++) {
                    // Check bits covered by this parity bit
                    if (((j + 1) & (i + 1)) != 0)
                        parity ^= data[j];
                }

                // For EVEN parity, parity = XOR result
                // For ODD parity, flip the parity bit
                if (parityType == 1) // 1 for odd
                    data[i] = (parity == 0) ? 1 : 0;
                else
                    data[i] = parity;
            }
        }
    }

    // Utility: check if number is power of 2
    static boolean isPowerOfTwo(int x) {
        return (x & (x - 1)) == 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter binary message (e.g., 1011): ");
        String msg = sc.nextLine();

        System.out.print("Enter parity type (0 = EVEN, 1 = ODD): ");
        int parityType = sc.nextInt();

        int m = msg.length();
        int r = getParityCount(m);
        int total = m + r;

        int[] data = new int[total];

        // Fill message bits in reverse order, skipping parity bit positions
        for (int i = total - 1, j = m - 1; i >= 0; i--) {
            if (!isPowerOfTwo(i + 1))
                data[i] = msg.charAt(j--) - '0';
        }

        calculateParity(data, parityType);

        System.out.print("\nHamming Code: ");
        for (int bit : data) System.out.print(bit);
        System.out.println();
    }
}
