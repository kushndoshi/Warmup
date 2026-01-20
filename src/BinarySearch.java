
public class BinarySearch {
    public static void main(String[] args) {
        int[] a = new int[] {1,2,3,4,5};
        int location = binarySearchIterative(a, 5);
        if (location != -1)
            System.out.println("Found target at " + location);
        else
            System.out.println("Target not found");
    }

    private static int binarySearchIterative(int[] a, int target) {

        int low = 0;
        int high = a.length - 1;

        while (low <= high){
            int mid = (low + high) / 2;

            if (a[mid] == target) {
                System.out.println("Found target at index " + mid);
                return mid;
            } else if (a[mid] > target)
            {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
            }

        return -1;
    }
}