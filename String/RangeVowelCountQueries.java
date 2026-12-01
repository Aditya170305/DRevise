import java.util.ArrayList;

public class RangeVowelCountQueries {
    
    public ArrayList<Integer> countVowels(String s, int[][] queries) {
        
        int n = s.length();
        
        int m = queries.length;
        
        int prefix [] = new int [n];
        
        char ch = s.charAt(0);
        
        if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'u' || ch == 'o') prefix[0] = 1;
        
        for(int i=1;i<n;i++){
            
            ch = s.charAt(i);
            
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'u' || ch == 'o') prefix[i] = prefix[i - 1] + 1;
            
            else prefix[i] = prefix[i - 1];
            
        }
        
        // for(int i=0;i<n;i++){
            
            
        //     System.out.print(prefix[i] + " ");
            
        // }
        
        ArrayList<Integer> ans = new ArrayList<Integer>();
        
        for(int i=0;i<m;i++){
            
            int start = queries[i][0];
            int end = queries[i][1];
            
            int value = 0;
            
            if(start == 0) value = prefix[end];
            
            else value = prefix[end] - prefix[start - 1];
            
            ans.add(value);
            
        }
        
        return ans;
        
    }
    
}
