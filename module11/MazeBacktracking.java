package module11;

public class MazeBacktracking {
    static int N=5; //size of matrix
    static boolean isSafe(int[][]maze,int x,int y){
        return(x>=0 && y>=0 && x<N && y<N && maze[x][y]==1);
    }
    public static boolean solveMaze(int[][]maze,int x,int y,int[][]result){
        if (x==N-1 && y==N-1 && maze[x][y]==1){
            result[x][y]=1;
            return true;
        }
        if (isSafe(maze,x,y)){
            result[x][y]=1;
            if (solveMaze(maze,x,y+1,result)) //forward
                return true;
            if (solveMaze(maze,x+1,y,result))  //downward
                return true;
            result[x][y]=0;  //Backtracking
            return false;
        }
        return false;
    }
    public static void main(String[] args) {
        int maze[][]={{1,0,0,1,1},
                {1,1,1,0,1},
                {0,0,1,0,0},
                {0,0,1,1,1},
                {1,0,1,0,1}};
        int [][] result=new int[N][N];
        if (solveMaze(maze,0,0,result)){
            for (int i=0;i<N;i++){
                for (int j=0;j<N;j++){
                    System.out.print(result[i][j]+" ");
                }
                System.out.println();
            }
        }
        else {
            System.out.println("No path exists");
        }
    }
}
