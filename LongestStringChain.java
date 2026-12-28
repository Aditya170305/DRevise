public class LongestStringChain{

  public boolean checkPossible(String s1 , String s2){

        int n = s1.length();

        int m = s2.length();

        if(n != m + 1) return false;

        int first = 0;
        int second = 0;

        while(first < n){

            if(second < m && s1.charAt(first) == s2.charAt(second)){

                first++;
                second++;

            }

            else{

                first++;

            }

        }

        return (first == n && second == m);

    }

    public int longestStrChain(String[] words) {
        
        int n = words.length;

        Arrays.sort(words , ( a , b ) -> a.length() - b.length());

        int dp [] = new int [n];

        Arrays.fill(dp , 1);

        int maxi = 1;

        for(int index=0;index<n;index++){

            for(int prev_index=0;prev_index<n;prev_index++){

                if(checkPossible(words[index] , words[prev_index]) && 1 + dp[prev_index] > dp[index]){

                    dp[index] = 1 + dp[prev_index];

                }

            }

            if(dp[index] > maxi){

                maxi = dp[index];

            }

        }

        return maxi;

    }
  
}
