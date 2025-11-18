package sorting;

public class insertionSort {

    public static void main(String[] args) {
        System.out.println();

        int[] arr = { 5, 4, 3, 2, 1 };
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        insrtSort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

    }

    public static void insrtSort(int[] arr) {
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            int key = arr[i];

            int j = i - 1;

            // Optimization: if the previous element is already smaller,
            // no need to enter the while loop (array already sorted till i).
            if (arr[j] <= key) {
                continue;
            }

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }

    }

}
