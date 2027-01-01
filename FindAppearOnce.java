class FindAppearOnce {

    static int optimalSolution(int[] arr, int n) {

        int xor = 0;

        for (int i = 0; i < n; i++) {
            xor = xor ^ arr[i];
        }

        return xor;
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 2, 4, 1, 4};
        int n = arr.length;

        int result = optimalSolution(arr, n);

        System.out.println("Single Number = " + result);
    }
}