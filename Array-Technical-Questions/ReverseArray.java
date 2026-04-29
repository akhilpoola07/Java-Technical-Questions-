public class ReverseArray {
    public static void reverse(int[] arr) {  // <-- fixed here
        int i = 0;
        int j = arr.length - 1;
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 5, 9};
        reverse(arr);
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}