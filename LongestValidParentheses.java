
import java.util.Deque;
import java.util.ArrayDeque;

public class LongestValidParentheses {

    public int longestValidParentheses(String s) {

        if (s == null || s.length() == 0)
            return 0;

        Deque<Integer> st = new ArrayDeque<>();
        st.push(-1);

        int ans = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                st.push(i);
            } else {
                st.pop();

                if (st.isEmpty()) {
                    st.push(i);
                } else {
                    ans = Math.max(ans, i - st.peek());
                }
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        LongestValidParentheses obj = new LongestValidParentheses();

        System.out.println(obj.longestValidParentheses("(()"));
        System.out.println(obj.longestValidParentheses(")()())"));
        System.out.println(obj.longestValidParentheses(""));
    }
}
