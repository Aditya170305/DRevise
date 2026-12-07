import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class PrintingLongestIncreasingSubsequence {
    
    public ArrayList<Integer> getLIS(int arr[]) {
        
        int n = arr.length;
        
        int dp [] = new int [n];
        
        int hash [] = new int [n];
        
        Arrays.fill(dp , 1);
        
        int maxi = 1;
        
        int lastIndex = 0;
        
        for(int index=0;index<n;index++){
            
            hash[index] = index;
            
            for(int prev_index=0;prev_index<index;prev_index++){
                
                if(arr[prev_index] < arr[index] && 1 + dp[prev_index] > dp[index]){
                    
                    dp[index] = 1 + dp[prev_index];
                    hash[index] = prev_index;
                    
                }
                
            }
            
            if(dp[index] > maxi){
                
                maxi = dp[index];
                lastIndex = index;
                
            }
            
        }
        
        ArrayList<Integer> ans = new ArrayList<Integer>();
        
        ans.add(arr[lastIndex]);
        
        while(hash[lastIndex] != lastIndex){
            
            lastIndex = hash[lastIndex];
            ans.add(arr[lastIndex]);
            
        }
        
        Collections.reverse(ans);
        
        return ans;
        
    }
    
}
