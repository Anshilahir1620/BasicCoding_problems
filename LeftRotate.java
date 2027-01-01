class LeftRotate {

    static int[] leftRotate(int arr[], int n) {

        if (n == 0) return arr;

        int temp = arr[0];

        for (int i = 1; i < n; i++) {
            arr[i - 1] = arr[i];
        }

        arr[n - 1] = temp;

        return arr;
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};
        int n = arr.length;

        int[] rotated_arr = leftRotate(arr, n);

        for (int i = 0; i < n; i++) {
            System.out.print(rotated_arr[i] + " ");
        }
    }
}