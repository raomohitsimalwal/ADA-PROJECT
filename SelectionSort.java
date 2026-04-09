public class SelectionSort {

    static int comparisonCount = 0;
    static int swapCount = 0;

    // Selection Sort Method
    static void selectionSort(int[] arr) {

        comparisonCount = 0;
        swapCount = 0;

        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < n; j++) {

                comparisonCount++;

                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            if (minIndex != i) {
                swap(arr, i, minIndex);
            }
        }
    }

    // Swap Method
    static void swap(int[] arr, int i, int j) {

        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

        swapCount++;
    }

    // Main Method
    public static void main(String[] args) {

        int[] arr = {35, 12, 48, 7, 22};

        selectionSort(arr);

        System.out.println("Sorted Array (Selection Sort):");
        ArrayUtils.printArray(arr);

        System.out.println("Comparisons: " + comparisonCount);
        System.out.println("Swaps: " + swapCount);
    }
}