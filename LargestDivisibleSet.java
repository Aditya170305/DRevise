public class LargestDivisibleSet{

  public List<Integer> largestDivisibleSubset(int[] nums) {
        
        int n = nums.length;

        Arrays.sort(nums);

        int dp [] = new int [n];

        int hash [] = new int [n];

        Arrays.fill(dp , 1);

        int maxi = 1;

        int lastIndex = 0;

        for(int index=0;index<n;index++){

            hash[index] = index;

            for(int prev_index=0;prev_index<index;prev_index++){

                if(nums[index] % nums[prev_index] == 0 && 1 + dp[prev_index] > dp[index]){

                    dp[index] = 1 + dp[prev_index];
                    hash[index] = prev_index;

                }

            }

            if(dp[index] > maxi){

                maxi = dp[index];
                lastIndex = index;

            }

        }

        List<Integer> ans = new ArrayList<Integer>();

        ans.add(nums[lastIndex]);

        while(hash[lastIndex] != lastIndex){

            lastIndex = hash[lastIndex];
            ans.add(nums[lastIndex]);

        }

        return ans;

    }
  
}
