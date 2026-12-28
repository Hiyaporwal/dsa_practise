import java.util.* ;
public class nqueens{
    public static boolean isSafeToPlace(char[][] board , int rowIndex, int colIndex ,int n){
        //check left horizontal
        int row = rowIndex ;
        int col = colIndex ;
        while(col>=0){
            if(board[row][col]=='Q'){
                return false ;
            }
            col-- ;
        }
        // check for upper diagonal
        row = rowIndex ;
        col = colIndex ;
        while(row>=0 && col>=0){
            if(board[row][col]=='Q'){
                return false ;
            }
            row-- ;
            col-- ;
        }
        // check for lower diagonal
        row = rowIndex ;
        col = colIndex ;
        while(row<n && col>=0){
            if(board[row][col]=='Q'){
                return false ;
            }
            row++ ;
            col-- ;
        }
        return true ;

    }
    public static void   solve(char[][] board , int n , int colIndex,List<List<String>> ans){
        // base case 
        if(colIndex>=n){
            List<String> temp = new ArrayList<>();
            for(int i = 0 ; i<n ;i++){
                temp.add(new String(board[i]));
            }
            ans.add(temp );
            return ;
        }
        for(int rowIndex=0 ; rowIndex<n ; rowIndex++){
            if(isSafeToPlace(board,rowIndex,colIndex,n)){
                board[rowIndex][colIndex] = 'Q';
                solve(board,n,colIndex+1,ans);
                // backstracking
                board[rowIndex][colIndex] = '.';
            }
        }

    }
    public static  List<List<String>> solveQueens(int n){
        char[][]board = new char[n][n];
        for(int i = 0 ; i<n ; i++){
            Arrays.fill(board[i],'.');
        }
        List<List<String>> ans = new ArrayList<>();
        int colIndex = 0 ;
        solve(board,n,colIndex,ans);
        return ans ;
    }
    public static void main(String[] args) {
        int n = 4 ;
        List<List<String>> ans = solveQueens(n);
        System.out.println(ans);
    }
}