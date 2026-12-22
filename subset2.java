import java.util.* ;
public class subset2 {
    public static void solve(int[] nums , List<Integer>output , int index , List<List<Integer>> ans){
        // base case
        if(index>=nums.length){
            ans.add(new ArrayList(output));
            return ;
        }
        int currvalue = nums[index];
        // include 
        output.add(currvalue);
        solve(nums,output,index+1,ans);
        // backtracking
        output.remove(output.size()-1);
        // exclude
        while(index+1<nums.length && nums[index]==nums[index+1]){
            index++ ;
        }
        solve(nums,output,index+1,ans);
    }
    public static List<List<Integer>> subset(int[] nums){
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> output = new ArrayList<>() ;
        int index = 0 ;
        solve(nums,output,index,ans);
        return ans ;


    }
    public static void main(String args[]){
        int nums[] = {1,2,2};
        List<List<Integer>> ans = subset(nums) ;
        System.out.println(ans);
    }

}
