public class houserobberrecursion{
    public static int solve(int nums[],int index){
        if(index>=nums.length){
            return 0 ;
        }
        int include = nums[index] + solve(nums,index+2);
        int exclude = 0 + solve(nums,index+1);
        int ans = Math.max(include,exclude);
        return ans ;
    }
    public static int rob (int nums[]){
        int index = 0 ;
        int ans = solve(nums,index);
        return ans ;
    }
    public static void main(String args[]){
        int nums[] = {1,2,3,1} ;
        int result = rob(nums);
        System.out.print(result);
    }
}