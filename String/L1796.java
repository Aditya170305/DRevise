public class L1796{

  public int secondHighest(String s) {
        
        int n = s.length();

        int maxi = Integer.MIN_VALUE;

        int second_maxi = Integer.MIN_VALUE;

        for(int i=0;i<n;i++){

            if(s.charAt(i) >= '0' && s.charAt(i) <= '9'){

                int num = s.charAt(i) - '0';

                if(num > maxi){

                    second_maxi = maxi;
                    maxi = num;

                }

                else if(num != maxi && num > second_maxi){

                    second_maxi = num;

                }

            }

        }

        return (second_maxi == Integer.MIN_VALUE) ? -1 : second_maxi;

    }
  
}
