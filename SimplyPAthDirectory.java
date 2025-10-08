import java.util.Stack;

public class SimplyPAthDirectory {
    public static void main(String[] args) {

        String s = "/../../cat///./uh/./th/..";
        Stack<String> st = new Stack<>();
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch != '/' && ch != '.') {
                sb.append(ch);    //or  use split() method
            } else if (ch == '/' && !sb.isEmpty()) {
                st.push(sb.toString());
                sb.setLength(0);
            } else if (i + 1 < s.length() && ch == '.' && s.charAt(i + 1) == '.' && !st.isEmpty()) {
                st.pop();
            }
        }
        for (String p : st) {
            System.out.print("/" + p);
        }
    }
}