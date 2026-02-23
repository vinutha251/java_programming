import java.util.*;
public class exception {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        sc.nextLine();
        String b =sc.nextLine();
        // try{
        //     System.out.println(a);
        // }
        try{
            // System.out.println(b);
            // System.out.println(a);
        } 
        catch(InputMismatchException e){
        System.out.println("invalid input");
        }
        catch(Exception e){
        System.out.println(e);
    }
    finally{
        System.out.println("ENd of the loop");
    }
    }
}
