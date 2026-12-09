public class MinimumAverageDifference{

  public int minimumAverageDifference(int[] nums) {
        
        int n = nums.length;

        long prefSum [] = new long [n];

        prefSum[0] = nums[0];

        for(int i=1;i<n;i++){

            prefSum[i] = prefSum[i - 1] + nums[i];

        }

        int ans = -1;

        long mini = Integer.MAX_VALUE;

        for(int i=0;i<n;i++){

            long first = prefSum[i];
            long second = prefSum[n - 1] - prefSum[i];

            long total_first = i + 1;
            long total_second = n - i - 1;

            long avg1 = first / total_first;

            long avg2 = (total_second == 0) ? 0 : second / total_second;

            long avg = Math.abs(avg1 - avg2);

            if(avg < mini){

                mini = avg;
                ans = i;

            }

            if(mini == 0) return i;

        }

        return ans;

    }
}
