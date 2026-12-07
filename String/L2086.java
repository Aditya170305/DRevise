public class L2086 {
    
    public int minimumBuckets(String hamsters) {
        
        int n = hamsters.length();

        int i = 0;

        int ans = 0;

        while(i < n){

            if(hamsters.charAt(i) == 'H'){

                if(i + 1 < n && hamsters.charAt(i + 1) == '.'){

                    ans++;
                    i = i + 3;

                }

                else if(i - 1 >= 0 && hamsters.charAt(i - 1) == '.'){

                    ans++;
                    i++;

                }

                else{

                    return -1;

                }

            }

            else{

                i++;

            }

        }

        return ans;

    }

}
