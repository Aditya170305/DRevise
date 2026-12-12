public class ReplaceElementsInAnArray{

  public int[] arrayChange(int[] nums, int[][] operations) {
        
        int n = nums.length;

        int m = operations.length;

        Map<Integer , Integer> mpp = new HashMap<Integer , Integer>();

        for(int i=0;i<n;i++){

            int ele = nums[i];

            mpp.put(ele , i);

        }

        for(int i=0;i<m;i++){

            int ele = operations[i][0];
            int new_ele = operations[i][1];

            int index = mpp.get(ele);

            nums[index] = new_ele;

            mpp.put(new_ele , index);

        }

        return nums;   

    }
  
}
