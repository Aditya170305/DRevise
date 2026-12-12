public class L3732{

  public long maxProduct(int[] nums) {
        
        int n = nums.length;

        long ans = 1L;

        int maxi = Integer.MIN_VALUE;
        int second_maxi = Integer.MIN_VALUE;

        for(int i=0;i<n;i++){

            if(Math.abs(nums[i]) > maxi){

                second_maxi = maxi;
                maxi = Math.abs(nums[i]);

            }

            else if(Math.abs(nums[i]) > second_maxi){

                second_maxi = Math.abs(nums[i]);

            }

        }

        return ans * maxi * second_maxi * 100000;

    }
  
}
