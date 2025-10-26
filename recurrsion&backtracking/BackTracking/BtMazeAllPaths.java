import java.util.Arrays;

public class BtMazeAllPaths {

    static void allPaths(int r, int c, boolean[][] maze, String path){
        if(r==maze.length-1 && c==maze[0].length-1){
            System.out.println(path);
            return;
        }
        if (!maze[r][c]) {
            return;
        }

        // marking visited as false
        maze[r][c] = false;

        if (r<maze.length-1) {
            allPaths(r+1, c, maze, path+'D');
        }
        if (c<maze[0].length-1) {
            allPaths(r, c+1, maze,  path+'R');
        }
        if (r>0) {
            allPaths(r-1, c, maze,  path+'U');
        }
        if (c>0) {
            allPaths(r, c-1, maze,  path+'L');
        }

        // changing values back to orignal form
        maze[r][c] = true;
    }

    static void allPathsPrint(int r, int c, boolean[][] maze, String p, int[][] path, int step){
        if(r==maze.length-1 && c==maze[0].length-1){
            path[r][c] = step;
            for (int[] arr : path) {
                System.out.println(Arrays.toString(arr));
            }
            System.out.println(p);
            System.out.println();
            return;
        }
        if (!maze[r][c]) {
            return;
        }

        // marking visited as false
        maze[r][c] = false;
        path[r][c] = step;

        if (r<maze.length-1) {
            allPathsPrint(r+1, c, maze, p+'D', path, step+1);
        }
        if (c<maze[0].length-1) {
            allPathsPrint(r, c+1, maze,  p+'R', path, step+1);
        }
        if (r>0) {
            allPathsPrint(r-1, c, maze,  p+'U', path, step+1);
        }
        if (c>0) {
            allPathsPrint(r, c-1, maze,  p+'L', path, step+1);
        }

        // changing values back to orignal form
        maze[r][c] = true;
        path[r][c] = 0;
    }
    public static void main(String[] args) {
        boolean[][] maze = {
            {true, true, true},
            {true, true, true},
            {true, true, true}
        };
        int[][] path  = new int[maze.length][maze[0].length];
        allPathsPrint(0,0,maze,"",path, 1);
    }
}
