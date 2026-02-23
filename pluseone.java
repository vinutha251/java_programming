import java.util.ArrayList;
import java.util.Scanner;
public class pluseone {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer> arr =new ArrayList<>();
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            arr.add(sc.nextInt());
           
        }
         System.out.println(arr);
         ArrayList<Integer> res =new ArrayList<>();
         
                for(int x:arr){
                    if(!res.contains(x))
                        res.add(x);
                }
                
                    System.out.println(res);
                }
            }
         

        //   for (int i=arr.size()-1;i>=0;i--)  {
        //     if(arr.get(i)<9){
        //         arr.set(i,arr.get(i)+1);
        //         System.out.println(arr);
        //         return;
        //     }
        //     arr.set(i,0);
        //   }
        //   arr.add(0,1);
        //   System.out.println(arr);
//     }
// }
