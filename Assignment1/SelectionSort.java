public class SelectionSort {
    public static void PrintArray(String[] names) {
        for (int i = 0; i < names.length; i++) {
            System.out.println(names[i]);
        }
        System.out.println();
    }

    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.println("Enter the number of names in the array");
        int n = scanner.nextInt();
        String[] names = new String[n];
        System.out.println("Enter the names");
        for (int i = 0; i < n; i++) {
            names[i] = scanner.next();
        }
        for (int i = 0; i < names.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < names.length; j++) {
                if (names[j].compareTo(names[minIndex]) < 0) {
                    minIndex = j;
                }
            }
            String temp = names[minIndex];
            names[minIndex] = names[i];
            names[i] = temp;
        }
        System.out.println("Sorted array is:");
        PrintArray(names);
        scanner.close();
    }
}
