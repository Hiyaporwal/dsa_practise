import java.util.*;
public class ratmaze{
    public static boolean isSafeToMove(int newx , int newy , int n , int[][] maze , boolean[][] visited){
        if(newx<0 || newx>=n || newy<0 || newy>=n){
            return false ;
        }
        else if (maze[newx][newy]==0){
            return false ;
        }
        else if(visited[newx][newy]==true){
            return false ;
        }
        else {
            return true ;
        }
    }
    public static void solve(int[][] maze , int srcx , int srcy , int destx , int desty,boolean[][] visited , ArrayList<String> ans, String path){
        int n = maze.length ;
        // base case 
        if(srcx == destx && srcy == desty){
            ans.add(path);
            return ;
        }
        visited[srcx][srcy]= true ;
        // up movement 
        int newx = srcx-1 ;
        int newy = srcy ;
        if(isSafeToMove(newx,newy,n ,maze,visited)){
            solve(maze,newx,newy,destx,desty,visited, ans,path + "U");
        }
        // down movement
        newx = srcx + 1 ;
        newy = srcy ;
        if(isSafeToMove(newx,newy,n,maze,visited)){
            solve(maze,newx,newy,destx,desty,visited,ans,path +"D");
        }
        // left movement
        newx = srcx ;
        newy = srcy -1 ;
        if(isSafeToMove(newx,newy,n,maze,visited)){
            solve(maze,newx,newy,destx,desty,visited,ans,path+"L") ;
        }
        // right movement 
        newx = srcx ; 
        newy = srcy + 1 ; 
        if(isSafeToMove(newx,newy,n,maze,visited)){
            solve(maze,newx,newy,destx,desty,visited,ans,path+"R");
        }
        // backstracking
        visited[srcx][srcy] = false ;
    }
    public static ArrayList<String> ratInMaze(int[][] maze) {
        // code here
        int n = maze.length ;
        int srcx = 0 ; 
        int srcy = 0 ; 
        int destx = n-1 ;
        int desty = n-1 ;
        boolean[][] visited = new boolean[n][n];
        ArrayList<String> ans = new ArrayList<>();
        String path = "";
        if(maze[0][0]==0 || maze[n-1][n-1]==0){
            return ans ;
        }
        solve(maze,srcx,srcy,destx,desty,visited,ans,path);
        Collections.sort(ans);
        return ans ;
    }
    public static void main(String args[]){
        int[][] maze = {{1,0,0,0},
                        {1,1,0,1},
                        {1,1,0,0},
                        {0,1,1,1}};
        ArrayList<String> ans = ratInMaze(maze);
        System.out.println(ans);
    }
}
