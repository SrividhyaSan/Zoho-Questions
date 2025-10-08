import java.util.Stack;

public class Opr_IsValid {
    public static void main(String[] args) {
        Stack<Integer> st =new Stack<>();
        String e="((a*b)d/e)",res ="valid";
        int n=e.length();
        char pre=' ',post;
        //boolean m[]=new boolean[n];
        for(int i=0;i<n;i++) {
            if(e.charAt(i)=='(')
                st.push(i);
            else if(e.charAt(i)==')')
            {	if(st.isEmpty())
            {
                res="invalid";
                break;
            }
            else st.pop();
            }
            else if (e.charAt(i)=='+'||e.charAt(i)=='-'||e.charAt(i)=='/'||e.charAt(i)=='*')
            {
                post=(i<n-1)?e.charAt(i+1):' ';
                System.out.println("pre,post "+pre+" "+post);
                if (!Character.isLetter(pre)||!(Character.isLetter(post)))
                {
                    //	System.out.print("invalid opr");
                    res="invalid";
                    break;
                }
            }
            pre=e.charAt(i);
        }
        if(res=="invalid")
            System.out.print("invalid");
        else System.out.print("valid");
    }}
