import java.util.*;
public class palindromestr {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        int i = 0;
        int j = str.length() - 1;
        // char[] charr = str.toCharArray();
        while (i < j) {
            if (str.charAt(i)!= str.charAt(j)) {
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

    
