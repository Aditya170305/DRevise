class Employee {
    public int id;
    public int importance;
    public List<Integer> subordinates;
};

public class EmployeeImportance{

  public void dfs(List<Employee> employees , boolean [] vis , int [] ans , int id , Map<Integer , Integer> mpp){

        int index = mpp.get(id);

        ans[0] = ans[0] + employees.get(index).importance;

        vis[index] = true;

        for(Integer sub : employees.get(index).subordinates){

            int sub_index = mpp.get(sub);

            if(!vis[sub_index]) dfs(employees , vis , ans , sub , mpp);

        }

    }

    public int getImportance(List<Employee> employees, int id) {
        
        int n = employees.size();

        boolean vis [] = new boolean [n + 1];

        int ans [] = new int [1];

        Map<Integer , Integer> mpp = new HashMap<Integer , Integer>();

        int index = 0;

        for(Employee emp : employees){

            mpp.put(emp.id , index);
            index++;

        }

        dfs(employees , vis , ans , id , mpp);

        return ans[0];

    }
  
}
