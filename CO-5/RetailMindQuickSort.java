public class RetailMindQuickSort {

    static void quickSort(int arr[], int low, int high) {

        if (low < high) {

            int pivot = partition(arr, low, high);

            quickSort(arr, low, pivot - 1);
            quickSort(arr, pivot + 1, high);
        }
    }

    static int partition(int arr[], int low, int high) {

        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (arr[j] < pivot) {
                i++;

                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    public static void main(String[] args) {

        int sales[] = {500, 200, 900, 300, 700};

        quickSort(sales, 0, sales.length - 1);

        System.out.println("Sorted Product Sales:");

        for (int s : sales) {
            System.out.print(s + " ");
        }
    }
}