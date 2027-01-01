class Array {

    static int[] largestElement(int arr[], int n) {

        int largest = arr[0];
        int slargest = Integer.MIN_VALUE;

        for (int i = 1; i < n; i++) {

            if (largest < arr[i]) {
                slargest = largest;
                largest = arr[i];
            }
            else if (largest > arr[i] && slargest < arr[i]) {
                slargest = arr[i];
            }
        }

        return new int[]{largest, slargest};
    }

    static int[] smallestElement(int arr[], int n) {

        int smallest = arr[0];
        int ssmallest = Integer.MAX_VALUE;

        for (int i = 1; i < n; i++) {

            if (arr[i] < smallest) {
                ssmallest = smallest;
                smallest = arr[i];
            }
            else if (arr[i] != smallest && ssmallest > arr[i]) {
                ssmallest = arr[i];
            }
        }

        return new int[]{smallest, ssmallest};
    }

    public static void main(String[] args) {

        int[] arr = {5, 4, 3, 2, 7, 1, 2, 0};
        int n = arr.length;

        int[] max = largestElement(arr, n);
        int[] min = smallestElement(arr, n);

        int largest = max[0];
        int slargest = max[1];

        int smallest = min[0];
        int ssmallest = min[1];

        System.out.println("Largest = " + largest);
        System.out.println("Second Largest = " + slargest);
        System.out.println("Smallest = " + smallest);
        System.out.println("Second Smallest = " + ssmallest);
    }
}