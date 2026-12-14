public class partioneqlsusetsum{
    public static boolean solve (int target , int[] nums, int index){
        // base case
        if(target==0){
            return true ;
        }
        if(target<0){
            return false ;

        }
        if (index>=nums.length){
            return false ;

        }
        // solving single case 
        boolean include = solve(target-nums[index] , nums , index+1) ;
        boolean exclude = solve(target,nums, index+1);
        return include || exclude ;

    }
    public static boolean solvepartion(int[] nums){
        int sum = 0 ;
        for(int i = 0 ; i<nums.length ; i++){
            sum = sum + nums[i];
        }
        if((sum & 1)==1){
            return false ;
        }
        int index = 1 ;
        int target = sum/2 ;
        boolean ans = solve(target, nums, index) ;
        return ans ;


    }
    public static void main(String[] args) {
        int[] nums = {1,5,12,5} ;
        boolean ans = solvepartion(nums) ;
        System.out.println(ans);
    }
}