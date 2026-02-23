// import java.util.*;
// public class stack {
//     public static void main(String[] args) {
//         Scanner sc=new Scanner(System.in);
//         String list=sc.nextLine();
//         char[] ch =new char[list.length()];
//         int t=-1;
//         for(int i=0;i<list.length();i++){
//             char chr=list.charAt(i);
//         if(chr=='{' || chr=='['|| chr=='('){
//             ch[++t]=chr;
//         }
//         else if (t!=-1)
//             {
//             if(chr=='}' && ch[t]=='{' || chr==')' && ch[t]=='(' || chr==']'&& ch[t]=='[')
//                 t--;
//         }
//         else{
//             System.out.println("NB");
//             return;
//         }
//     }
//     if(t==-1)
//         System.out.println("balanced");
//     else
//         System.out.println("NB");
//     }
    
// }

// using the stack operations check whether the paranthesis is balanced or not

import java.util.*;
public class stack {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String list=sc.nextLine();
        Stack<Character> st=new Stack<>();
        int t=-1;
        for(int i=0;i<list.length();i++){
            char chr=list.charAt(i);
        if(chr=='{' || chr=='['|| chr=='('){
            st.push(chr);
        }
        else if (!st.isEmpty())
            {
            if(chr=='}' && st.peek()=='{' || chr==')' && st.peek()=='(' || chr==']'&& st.peek()=='[')
                st.pop();
        }
        else{
            System.out.println("NB");
            return; 
        }
    }
    if(st.isEmpty())
        System.out.println("balanced");
    else
        System.out.println("NB");
    }
    
}

