public class L2053{

  public String kthDistinct(String[] arr, int k) {
        
        int n = arr.length;

        Map<String , Integer> mpp = new LinkedHashMap<String , Integer>();

        int count_distinct = 0;

        for(int i=0;i<n;i++){

            String str = arr[i];

            if(mpp.containsKey(str)){

                mpp.put(str , mpp.get(str) + 1);

            }

            else{

                mpp.put(str , 1);
                count_distinct++;

            }

        }

        if(count_distinct < k) return "";

        for(Map.Entry<String , Integer> en : mpp.entrySet()){

            String key = en.getKey();
            int value = en.getValue();

            if(value == 1) k--;

            if(k == 0) return key;

        }

        return "";

    }
  
}
