import java.util.*;
public class combination2 {
    public static  void solve(int[] candidates,int target, int index ,List<Integer> output , List<List<Integer>> ans){
        // base case 
        if(target==0){
            ans.add(new ArrayList<>(output));
            return ;
        }
        if(index>=candidates.length){
            return ;
        }
        if(target<0){
            return ;
        }
        // include 
        output.add(candidates[index]);
        solve(candidates,target-candidates[index],index+1,output,ans);
        // backstracking
        output.remove(output.size()-1);
        //exclude
        while(index+1<candidates.length && candidates[index]==candidates[index+1]){
            index++ ;
        }
        solve(candidates,target,index+1,output,ans);
    }
    public static List<List<Integer>> combination(int[] candidates , int target){
        Arrays.sort(candidates);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> output = new ArrayList<>();
        int index = 0 ; 
        solve(candidates,target,index,output,ans);
        return ans ;

    }
    public static void main(String args[]){  
        int candidates[] = {10,1,2,7,6,1,5} ;
        int target = 8;
        List<List<Integer>> ans = combination(candidates,target) ;
        System.out.println(ans);
    }
}
