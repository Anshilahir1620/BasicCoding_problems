class DuplicateInArray {

    static int removeDuplicate(int[] arr, int n) {

        if (n == 0) return 0;

        int i = 0;

        for (int j = 1; j < n; j++) {

            if (arr[j] != arr[i]) {
                arr[i + 1] = arr[j];
                i++;
            }
        }

        return i + 1;
    }

    public static void main(String[] args) {

        int[] arr = {1,2,2,3,3,3,4,5,5,6,7};
        int n = arr.length;

        int k = removeDuplicate(arr, n);

        for (int i = 0; i < k; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}