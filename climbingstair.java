public class climbingstair {
    public static int climbingstair(int n){
        if(n==1){
            return 1 ;
        }
        if(n==2){
            return 2 ;
        }
        int ans = climbingstair(n-1) + climbingstair(n-2);
        return ans ;
    }
    public static void main(String args[]){
        int n = 3 ; 
        int result = climbingstair(n);
        System.out.print(result);
    }
    
}
