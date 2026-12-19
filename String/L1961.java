public class L1961{
  public boolean isPrefixString(String s, String[] words) {
        
        int n = s.length();

        int m = words.length;

        int i = 0;

        int j = 0;

        while(i < n && j < m){

            int k = 0;

            while(k < words[j].length() && i < n){

                if(words[j].charAt(k) != s.charAt(i)) return false;
                k++;
                i++;

            }

            if(k != words[j].length()) return false;

            j++;

        }

        if(i != n) return false;

        return true;

    }
  
}
