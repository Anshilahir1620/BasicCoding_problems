class FindMissNum {

    static int missNum(int[] arr, int n) {

        for (int i = 1; i <= n; i++) {

            int flag = 0;

            for (int j = 0; j < n - 1; j++) {

                if (arr[j] == i) {
                    flag = 1;
                    break;
                }
            }

            if (flag == 0) {
                return i;
            }
        }

        return -1;
    }

    static int  OptimalSolution(int[] arr, int n) // TM O(n) SP O(1)
    {
        int sum = (n*(n+1))/2;
        int s2=0;
        for(int i=0;i<n-1;i++)
        {
            s2 += arr[i];

        }
        return sum-s2;
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 4, 5};
        int n = arr.length; 

        int result = missNum(arr, n);

        int OptimalResult=OptimalSolution(arr,n);
        System.out.println(OptimalResult);

        System.out.println("Missing Number = " + result);
    }
}