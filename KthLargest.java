import java.util.Arrays;

class KthLargest {
    public static void main(String[] args) {
        int[] arr = {10, 20, 5, 40, 30};
        int k = 2;

        Arrays.sort(arr);

        System.out.println("Kth largest element: " + arr[arr.length - k]);
    }
}
