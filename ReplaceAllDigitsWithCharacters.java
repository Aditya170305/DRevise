public class ReplaceAllDigitsWithCharacters{

  public char shift(char c , char x){

        return (char)(c + (x - '0'));

    }

    public String replaceDigits(String s) {
        
        int n = s.length();

        StringBuilder ans = new StringBuilder(s);

        for(int i=0;i<n;i++){

            if(i % 2 == 1){

                ans.setCharAt(i , shift(s.charAt(i - 1) , s.charAt(i)));

            }

        }

        return ans.toString();

    }
  
}
