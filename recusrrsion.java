import java.util.*;
public class recusrrsion {
    static int qwer(int x)
    {
        if(x==1)
            return 1;
        if(x%2==0)
            return qwer(x-1)+1;
        else
            return qwer(x-2)+5;
    }
    public static void main(String[] args) {
System.out.println(qwer(10));        
    }
}
