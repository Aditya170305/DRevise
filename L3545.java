public class L3545{

  public int minDeletion(String s, int k) {
        
        int n = s.length();

        int freq [] = new int [26];

        int count = 0;

        for(int i=0;i<n;i++){

            char ch = s.charAt(i);

            if(freq[ch - 'a'] == 0) count++;
            freq[ch - 'a']++;

        }

        if(count <= k) return 0;

        Arrays.sort(freq);

        int ans = 0;

        for(int i=0;i<26;i++){

            if(freq[i] != 0 && count > k){

                ans = ans + freq[i];
                count--;

            }

            if(count == k) break;

        }

        return ans;

    }
  
}
