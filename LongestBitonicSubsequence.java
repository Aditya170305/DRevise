public class LongestBitonicSubsequence{

  public int longestBitonic(int[] arr) {
        
        int n = arr.length;
        
        int dp1 [] = new int [n];
        
        Arrays.fill(dp1 , 1);
        
        for(int index=0;index<n;index++){
            
            for(int prev_index=0;prev_index<index;prev_index++){
                
                if(arr[prev_index] < arr[index] && 1 + dp1[prev_index] > dp1[index]){
                    
                    dp1[index] = 1 + dp1[prev_index];
                    
                }
                
            }
            
        }
        
        int dp2 [] = new int [n];
        
        Arrays.fill(dp2 , 1);
        
        for(int index=n-1;index>=0;index--){
            
            for(int prev_index=n-1;prev_index>index;prev_index--){
                
                if(arr[prev_index] < arr[index] && 1 + dp2[prev_index] > dp2[index]){
                    
                    dp2[index] = 1 + dp2[prev_index];
                    
                }
                
            }
            
        }
        
        int maxi = 0;
        
        for(int i=0;i<n;i++){
            
            if(dp1[i] > 1 && dp2[i] > 1) maxi = Math.max(maxi , dp1[i] + dp2[i] - 1);
            
        }
        
        return maxi;
        
    }

}
