public class L1992{

  public void dfs(int row , int col , int [][] vis , int [] dr , int [] dc , int [][] land , List<Integer> top_bottom , int n , int m){

        top_bottom.set(2 , Math.max(row , top_bottom.get(2)));
        top_bottom.set(3 , Math.max(col , top_bottom.get(3)));

        vis[row][col] = 1;

        for(int i=0;i<4;i++){

            int nrow = row + dr[i];
            int ncol = col + dc[i];

            if(nrow < n && nrow >= 0 && ncol < m && ncol >= 0 && land[nrow][ncol] == 1 && vis[nrow][ncol] == 0){

                dfs(nrow , ncol , vis , dr , dc , land , top_bottom , n , m);

            }

        }

    }

    public int[][] findFarmland(int[][] land) {
        
        int n = land.length;

        int m = land[0].length;

        int vis [][] = new int [n][m];

        List<List<Integer>> list = new ArrayList<>();

        for(int i=0;i<n;i++){
            
            for(int j=0;j<m;j++){

                if(land[i][j] == 1 && vis[i][j] == 0){

                    List<Integer> top_bottom = new ArrayList<Integer>();

                    top_bottom.add(i);
                    top_bottom.add(j);

                    top_bottom.add(i);
                    top_bottom.add(j);

                    int dr [] = {-1 , 0 , +1 , 0};
                    int dc [] = {0 , +1 , 0 , -1};

                    dfs(i , j , vis , dr , dc , land , top_bottom , n , m);

                    list.add(new ArrayList<>(top_bottom));

                }

            }

        }

        int ans [][] = new int [list.size()][4];

        for(int i=0;i<list.size();i++){

            List<Integer> l = list.get(i);

            int index = 0;

            for(Integer it : l){

                ans[i][index++] = it;

            }

        }

        return ans;

    }
  
}
