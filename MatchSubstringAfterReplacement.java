public class MatchSubstringAfterReplacement{

  public boolean matchReplacement(String s, String sub, char[][] mappings) {
        
        Map<Character , Set<Character>> mpp = new HashMap<>();

        for(int i=0;i<mappings.length;i++){

            char ch1 = mappings[i][0];
            char ch2 = mappings[i][1];

            if(mpp.get(ch1) == null){

                mpp.put(ch1 , new HashSet<>());

            }

            mpp.get(ch1).add(ch2);
            
        }

        int n = s.length();

        int m = sub.length();

        for(int i=0;i<=n-m;i++){

            boolean found = true;

            for(int j=0;j<m;j++){

                char ch1 = sub.charAt(j);
                char ch2 = s.charAt(i + j);

                if(ch1 != ch2){

                    if(!mpp.containsKey(ch1) || !mpp.get(ch1).contains(ch2)){

                        found = false;
                        break;

                    }

                }

            }

            if(found) return true;

        }

        return false;

    }
}
