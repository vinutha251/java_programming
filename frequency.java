import java.util.Scanner;

public class frequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         int n=sc.nextInt();

        int[] arr= new int[n];

        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            int count=0;
            for(int j=0;j<n;j++)
            {
                if(arr[i]==arr[j])
                {
                    count++;
                }
            }
            if(count==1)
            {
                System.out.println(arr[i]+" "+count);// TIME COMPPLEXITY IS O(N^2)
            }
        }
    }
}
// import java.util.Scanner;

// public class frequency {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//          int n=sc.nextInt();
//         int[] arr= new int[n];

//         for(int i=0;i<n;i++)
//         {
//             arr[i]=sc.nextInt();
//         }
//         for(int i=0;i<n;i++){
//             for(int j=0;j<n;j++){ //j=i+1 for adding frequency of only distinct elements
//                 if(i!=j)
//                 System.out.println(arr[i] + " " + arr[j] );
//             }
//         }
//     }
// }