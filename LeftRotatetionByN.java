class LeftRotatetionByN
{
    
    static int[] NRotation(int arr[], int n , int d) {



    int[] temp = new int[d];
      for(int i=0;i<d;i++)   // time Com = O(d) , Space Com O(d)
      {
        temp[i]=arr[i];
      }
      for(int i=d;i<n;i++) // time com : O(n-d)   total ==O(N+d)
      {
        arr[i-d]=arr[i];
      }
      for(int i=n-d;i<n;i++) // time com : O(d)
      {
        arr[i]=temp[i-(n-d)];
      }
      return arr;

    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5,6,7};
        int n = arr.length;
        int d=3;

        int[] rotated_arr = NRotation(arr, n,d);

        for (int i = 0; i < n; i++) {
            System.out.print(rotated_arr[i] + " ");
        }
    }
}
