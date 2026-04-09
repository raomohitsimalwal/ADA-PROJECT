import java.util.Scanner;

public class LinearSearch {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = new int[5];

        System.out.println("Enter array elements:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("\nArray elements:");
        for (int num : arr) {   // cleaner loop
            System.out.print(num + " ");
        }

        System.out.println("\n\nEnter element to search:");
        int target = sc.nextInt();

        linearSearch(arr, target);   // ✅ FIXED (case-sensitive)

        sc.close();
    }

    public static void linearSearch(int[] arr, int target) {

        boolean isFound = false;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == target) {
                System.out.println("Element found at index: " + i);
                isFound = true;
                break;
            }
        }

        if (!isFound) {
            System.out.println("Element not found in list!");
        }
    }
}