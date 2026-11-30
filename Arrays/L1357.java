import java.util.HashMap;
import java.util.Map;

public class L1357 {
    
    int n;
    int discount;
    int products [];
    int prices [];
    int customer_count;
    Map<Integer , Integer> mpp;
    boolean mark_products;

    public L1357(int n, int discount, int[] products, int[] prices) {
        
        this.n = n;
        this.discount = discount;
        this.products = products;
        this.prices = prices;
        this.customer_count = 0;
        this.mpp = new HashMap<Integer , Integer>();
        this.mark_products = false;

    }

    public void mark(){

        if(mark_products) return;

        int len = products.length;

        for(int i=0;i<len;i++){

            int val = products[i];

            mpp.put(val , i);

        }

        mark_products = true;

    }
    
    public double getBill(int[] product, int[] amount) {

        if(!mark_products) mark();
        
        customer_count++;

        int len = product.length;

        double ans = 0;

        for(int i=0;i<len;i++){

            int product_id = product[i];

            int index = mpp.get(product_id);

            ans = ans + (amount[i] * prices[index]);


        }

        if(customer_count == n){

            ans = ans * ((100 - discount) / 100.0);
            customer_count = 0;

        }

        return ans;

    }

}
