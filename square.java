import java.util.Scanner;

public class square {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();

        int index = 0;
        long sum = 0;

        while (n > 0) {
            int digit = (int)(n % 10);
            sum +=(int) Math.pow(digit, index);

            n /= 10;
            index++;
        }

        System.out.println(sum);
        sc.close();
    }
}
