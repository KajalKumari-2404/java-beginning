import java.util.*;

public class StackExample {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();

        st.push(10);
        st.push(20);
        st.push(30);

        System.out.println(st);

        System.out.println("Top: " + st.peek());

        st.pop();

        System.out.println("After Pop: " + st);
    }
}
