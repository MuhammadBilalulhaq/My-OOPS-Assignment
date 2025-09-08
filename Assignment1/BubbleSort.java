import java.util.Scanner;
public class BubbleSort{
    public static void PrintArray(String[]names){
        for(int i=0;i<names.length;i++){
            System.out.println(names[i]);
        }
        System.out.println();
    }
    public static void main(String[]args){
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the number of names in the array");
        int n=scanner.nextInt();
        String[]names=new String[n];
        System.out.println("Enter the names");
        for(int i=0;i<n;i++){
            names[i]=scanner.next();
        }
        for(int i=0;i<names.length-1;i++){
            for(int j=0;j<names.length-i-1;j++){
                if(names[j].compareTo(names[j+1])>0){
                    String temp=names[j];
                    names[j]=names[j+1];
                    names[j+1]=temp;
                }
            }

        }
        System.out.println("Sorted array is:");
        PrintArray(names);
        scanner.close();
    }
}