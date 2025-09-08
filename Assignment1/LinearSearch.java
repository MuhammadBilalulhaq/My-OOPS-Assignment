public class LinearSearch {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.println("Enter the number of names in the array");
        int n = scanner.nextInt();
        String[] names = new String[n];
        System.out.println("Enter the names");
        for (int i = 0; i < n; i++) {
            names[i] = scanner.next();
        }
        System.out.println("Enter the name to be searched");
        String key = scanner.next();
        boolean found = false;
        for (int i = 0; i < names.length; i++) {
            if (names[i].equals(key)) {
                System.out.println("Name found at index " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Name not found in the array");
        }
        scanner.close();
    }
}
