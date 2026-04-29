public class MaxInArray{
    public static void main(String[] args) {
        int[] arr = {10, 20, 5, 9};
        System.out.println("Max: " + findMax(arr));
    }

    public static int findMax(int[] arr) {
        int max = arr[0];
        for (int num : arr) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }
}