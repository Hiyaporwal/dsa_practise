// recursion
public class dosubsequencewithsumkexist {
    public static boolean solve(int arr[] , int k , int sum , int index){
        // base case 
        if(index>=arr.length){
            if(sum==k){
                return true ;
            }
            else {
                return false ;
            }
            
        }
        boolean exclude = solve(arr,k,sum,index+1);
        boolean include = solve(arr,k,sum+arr[index],index+1);
        boolean finalans = exclude || include ;
        return finalans ;
    }
    public static boolean susequence(int arr[] , int k){
        int sum = 0 ; 
        int index = 0 ; 
        boolean ans = solve(arr,k,sum,index);
        return ans ;
    }
    public static void main(String args[]){
        int arr[] = {1,2,3,4,5};
        int k = 9 ;
        boolean ans = susequence(arr,k) ;
        System.out.println(ans);
    }
}
