import java.util.Scanner;

public class palindrome {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];

        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int i = 0;
        int j = n - 1;

        while (i < j) {
            if (a[i] != a[j]) {
                System.out.println("not palindrome");
                return;
            }
            i++;
            j--;
        }

        System.out.println("palindrome");
        sc.close();
    }
}
