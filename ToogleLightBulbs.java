public class ToogleLightBulbs{
  public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        Map<Integer , Boolean> mpp = new HashMap<Integer , Boolean>();

        for(Integer ele : bulbs){

            if(mpp.containsKey(ele)){

                mpp.put(ele , (mpp.get(ele) ? false : true));

            }

            else{

                mpp.put(ele , true);

            }

        }

        List<Integer> ans = new ArrayList<Integer>();

        for(Map.Entry<Integer , Boolean> en : mpp.entrySet()){

            int key = en.getKey();
            boolean val = en.getValue();

            if(val) ans.add(key);

        }

        Collections.sort(ans);

        return ans;

    }
  
}
