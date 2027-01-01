class LongestSubarray
{
    public static void(String[]args)
    {
        int[] arr = {1,2,3,1,1,1,1}
        int k=3;
        int n = arr.length;
        int sum =0;
        int maxlen=0;

        for(int i=0;i<n;i++)
        {
            sum += arr[i];

            if(sum==k)
            {
                maxlen = Math.max(maxlen,i+1) 
            }
        }
    }
}