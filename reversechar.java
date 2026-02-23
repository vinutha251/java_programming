import java.util.*;
public class reversechar {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        char[] charr = str.toCharArray();
        int i=0,j=str.length()-1;
        while(i<j){   //String rev ="";
        char t=charr[i];//for( int i=str.length()-1;i>=0;i--)
        charr[i]=charr[j];//
        charr[j]=t;
        i++;
        j--;
            }
            String rev = new String(charr);
            System.out.println(Arrays.toString(charr));
            System.out.println(rev);
        }
    }

