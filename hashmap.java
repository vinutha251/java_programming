import java.util.*;
public class hashmap {
    public static void main(String[] args) {
        HashMap<Integer,Integer>hm = new HashMap<>();
        hm.put(1,10);
        hm.put(3,80);
        System.out.println(hm);
        System.out.println(hm.get(3));
        hm.remove(3);
        System.out.println(hm);
        hm.put(5,200);
        hm.put(2,250);
        System.out.println(hm);
        System.out.println(hm.containsKey(2));
        System.out.println(hm.containsValue(200));
        
    }
}
