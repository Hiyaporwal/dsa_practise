import java.util.* ;
public class combinationsum1{
    public static void solve(int[] candidates , int target , List<Integer> output , int index , List<List<Integer>> ans){
        // base case
        if(target==0){
            ans.add(new ArrayList(output));
            return ;
        }
        if(index>=candidates.length){
            return ;
        }
        if(target<0){
            return ;
        }
        //include
        output.add(candidates[index]);
        // backstracking
        solve(candidates,target-candidates[index],output,index,ans);
        output.remove(output.size()-1);
        //exclude
        solve(candidates,target,output,index+1,ans);
    }
    public static List<List<Integer>> combination(int[] candidates , int target){
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> output = new ArrayList<>() ;
        int index=0 ;
        solve(candidates,target,output,index,ans);
        return ans;
    }
    public static void main(String args[]){
        int candidates[] = {2,3,6,7} ;
        int target = 8;
        List<List<Integer>> ans = combination(candidates,target) ;
        System.out.println(ans);
    }

    
}
