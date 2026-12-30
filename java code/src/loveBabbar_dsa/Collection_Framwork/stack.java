package loveBabbar_dsa.Collection_Framwork;

import java.util.Stack;

public class stack {
    static void main() {
        Stack<Integer> st  =new Stack<>();
         st.push(20);
         System.out.println(st);

        st.push(30);
        System.out.println(st);

        st.push(40);
        System.out.println(st);

        st.pop();
        System.out.println(st);

//        st.peek();
        System.out.println(st.peek());

        // search
        System.out.println(st.search(20));

        // empty
        System.out.println(st.empty());

        st.push(10);
        System.out.println(st);

    }
}
