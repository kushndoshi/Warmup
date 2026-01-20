import java.util.Arrays;

public class MergeSort {

    public static void main(String[] args) {
        int[] a = new int[]{3,2,1,4,5};
        System.out.println("Before sorting: " + Arrays.toString(a));
        mergeSort(a, 0, a.length - 1);
        System.out.println("After sorting: " + Arrays.toString(a));
    }

    static void mergeSort(int[] a, int low, int high) {
        if (low < high) {
            int mid = (low + high) / 2;
            mergeSort(a, low, mid);
            mergeSort(a, mid + 1, high);
            merge(a, low, mid, high);
        }
    }

    static void merge(int[] a, int low, int mid, int high) {
        int[] temp = new int[high - low + 1];

        int i = low;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= high) {
            temp[k++] = a[i] < a[j] ? a[i++] : a[j++];
        }

        while (i <= mid) {
            temp[k++] = a[i++];
        }

        while (j <= high) {
            temp[k++] = a[j++];
        }
        k = 0;
        for (i = low; i <= high; i++) {
            a[i] = temp[k++];
        }
    }
}
