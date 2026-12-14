// recursion approch
// public class jumpgame{
//     public static boolean solve(int index , int[] nums){
//         if(index==nums.length-1){
//             return true ;
//         }
//         if(index>=nums.length){
//             return false ;
//         }
//         if(nums[index]==0){
//             return false ;
//         }
//         int maxjump = nums[index] ;
//         boolean ans = false ;
//         for(int jump =1 ; jump<=maxjump ; jump++){
//             boolean recans = solve(index+jump, nums);
//             ans = ans || recans ;

//         }
//         return ans ;
//     }
//     public static void main(String args[]){
//         int nums[] = {2,3,1,1,4};
//         boolean ans = solve(0, nums) ;
//         System.out.println(ans);
//     }

// }


// grredy approch 
public class solution {
    public static  boolean jump(int[]nums){
        int maxjump = 0 ;
        for(int i = 0 ; i<nums.length ; i++){
            if(i>maxjump){
                return false ;
            }
            maxjump = Math.max(maxjump,i+nums[i]);
        }
        if(maxjump>=nums.length-1){
            return true ;
        }
        return false ;
    }
    public static void main(String args[]){
        int nums[] = {2,3,1,1,4};
        boolean ans = jump(nums) ;
        System.out.println(ans);
    }
}