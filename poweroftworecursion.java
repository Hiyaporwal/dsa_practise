public class poweroftworecursion {
    public static int power(int n){
        if(n==0){
            return 1 ;
        }
        int ans = 2*power(n-1);
        return ans ;
    }
    public static void main(String args[]){
        int n = 5 ; 
        int result = power(n);
        System.out.print(result);
    }
    
}
