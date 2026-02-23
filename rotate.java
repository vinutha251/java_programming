// import java.util.Scanner;

// public class rotate {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);

//         int n = sc.nextInt();
//         int k = sc.nextInt();

//         int[] arr = new int[n];
//         for (int i = 0; i < n; i++) {
//             arr[i] = sc.nextInt();
//         }

//         k = k % n;   // important  to  handle when k is greater than n

//         while (k != 0) {
//             int temp = arr[n - 1];

//             for (int i = n - 2; i >= 0; i--) {
//                 arr[i + 1] = arr[i];
//             }

//             arr[0] = temp;
//             k--;
//         }

//         // print array
//         for (int i = 0; i < n; i++) {
//             System.out.print(arr[i] + " ");
//         }

//         sc.close();
//     }
// }
import java.util.Scanner;  // 

public class rotate {

    // helper function to reverse part of the array
    public static void reverse(int[] arr, int i, int j) {
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // handle cases where k > n when k<n the remainder will be the smaller number
        k = k % n;

        // right rotation using reverse
        reverse(arr, 0, n - 1);//k-1 for counter clockwise rotation
        reverse(arr, 0, k - 1);//k,n-1
        reverse(arr, k, n - 1);//n-1

        // print result
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i]+" " );
        }

        sc.close();
    }
}
