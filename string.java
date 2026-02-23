// import java.util.Scanner;
// public class string {
//     public static void main(String[] args) {
//          int u=0,l=0,d=0;
//     Scanner sc=new Scanner(System.in);
//     String str =sc.nextLine();
    
//     for(int i=0;i<str.length();i++){
//         System.out.print(str.charAt(i));
//         char Ch =str.charAt(i);
//          if (Ch>=65 && Ch<=90)
//             u++;
//       else if (Ch>=97 && Ch<=122)
//             l++;
//         else if (Ch>=48 && Ch<=57)
//             d++;
//     }
//     System.out.println();
//     System.out.println("u -"+u+"l-"+l+"d-"+d);
//     }
// }

// Another method to solve the problem

// import java.util.Scanner;
// public class string {
//     public static void main(String[] args) {
//     int a=0,d=0;
//     Scanner sc=new Scanner(System.in);
//     String str =sc.nextLine();
    
//     for(int i=0;i<str.length();i++){
//         System.out.print(str.charAt(i));
//         char ch=str.charAt(i);
//         if(Character.isAlphabetic(ch))
//             a++;
//         else if(Character.isDigit(ch))
//             d++;

//     }
//     System.out.println();
//     System.out.println(a);
//     System.out.println(d);
// }
// }

//If we want to print only Sypecial characters

import java.util.*;
public class string{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        String v=sc.nextLine();
        int  s=0;
        for (int i = 0; i < v.length(); i++) {
            char ch=v.charAt(i);
            if(!Character.isLetter(ch)&&(!Character.isDigit(ch)))
                s++;
        }
            System.out.println("s-"+s);
        
    }
}