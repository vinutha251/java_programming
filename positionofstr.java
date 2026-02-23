import java.util.*;
public class positionofstr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str =sc.nextLine();
        int n = sc.nextInt();
        n=n%26;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)-n<97)
            System.out.print((char)(str.charAt(i)-n+26));
        else
            System.out.print((char)(str.charAt(i)-n));
        }  
        
        }
      

    }
