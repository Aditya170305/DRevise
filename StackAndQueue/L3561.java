import java.util.Stack;

public class L3561 {
    
    public String resultingString(String s) {
        
        int n = s.length();

        Stack<Character> st = new Stack<Character>();

        for(int i=0;i<n;i++){

            char ch = s.charAt(i);

            if(!st.isEmpty()){

                char ch_s = st.peek();

                if((ch == 'a' && ch_s == 'z') || (ch == 'z' && ch_s == 'a')){

                    st.pop();

                }

                else if((char)(ch + 1) == ch_s || (char)(ch - 1) == ch_s){

                    st.pop();

                }

                else{

                    st.add(ch);

                }

            }

            else{

                st.add(ch);

            }

        }

        StringBuilder ans = new StringBuilder();

        while(!st.isEmpty()){

            ans.append(st.pop());

        }

        return ans.reverse().toString();

    }
    
}
