import java.util.ArrayList;
import java.util.Collections;
public class Arraylist {
    public static void main(String[] args) {
        ArrayList<Integer> arr =new ArrayList<>();
        arr.add(6);
        arr.add(8);
        System.out.println(arr);
        System.out.println(arr.get(0));// to get the varlue of the position
        arr.add(20);//adding thorough elements
        arr.add(40);
        System.out.println(arr);
        arr.set(1,90);
        System.out.println(arr);
        arr.add(1,200);
        System.out.println(arr);
        arr.remove(2); 
        System.out.println(arr);
        arr.remove(Integer.valueOf(20));// gives error as index 20 is not there if we use (arr.remove(20) )method
        arr.remove(Integer.valueOf(22));// nothing changes 
        System.out.println(arr); 
        arr.remove(Integer.valueOf(20));//removes the first number which is 20 
        System.out.println(arr);
        Collections.sort(arr);
        System.out.println(arr);
   Collections.sort(arr, Collections.reverseOrder());//decreasing order
        System.out.println(arr);
        arr.sort((a,b)->a-b);//in ascending order
        System.out.println(arr);

    }
    
}
