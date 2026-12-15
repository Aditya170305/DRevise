public class LevelOfNode{

  public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {
        
        int V = adj.size();
        
        int vis [] = new int [V];
        
        Queue<Integer> q = new LinkedList<Integer>();
        
        q.add(0);
        vis[0] = 1;
        
        int level = 0;
        
        while(!q.isEmpty()){
            
            int size = q.size();
            
            for(int i=0;i<size;i++){
                
                int node = q.poll();
                
                if(node == x) return level;
                
                for(Integer it : adj.get(node)){
                    
                    if(vis[it] == 0){
                        
                        vis[it] = 1;
                        q.add(it);
                        
                    }
                    
                }
                
            }
            
            level++;
            
        }
        
        return -1;
        
    }
  
}
