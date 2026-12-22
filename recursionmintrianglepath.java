import java.util.* ;
public class recursionmintrianglepath{
    public static int solve(List<List<Integer>>triangle , int rowindex , int colindex){
        // base case 
        if(rowindex==triangle.size()-1){
            return triangle.get(rowindex).get(colindex);
        }
        int downans = solve(triangle,rowindex+1,colindex);
        int diagnolans = solve(triangle,rowindex+1,colindex+1) ;
        int finalans = triangle.get(rowindex).get(colindex) + Math.min(downans,diagnolans);
        return finalans ;

    }
    public static int minimumpath(List<List<Integer>> triangle){
        int rowindex = 0 ;
        int colindex =0 ;
        int ans = solve(triangle,rowindex,colindex);
        return ans ;
    }
    public static void main(String args[]){
        List<List<Integer>> triangle = new ArrayList<>() ;
        triangle.add(Arrays.asList(2));
        triangle.add(Arrays.asList(3,4));
        triangle.add(Arrays.asList(6,5,7));
        triangle.add(Arrays.asList(4,1,8,3));
        int ans = minimumpath(triangle) ;
        System.out.println(ans);
    }
}