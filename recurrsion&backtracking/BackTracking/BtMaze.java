import java.util.ArrayList;

public class BtMaze {

    static int countWays(int r, int c){
        if(r==1||c==1){
            return 1;
        }
        int left = countWays(r-1, c);
        int right = countWays(r, c-1);
        return left+right;
    }
    static void printPath(int r, int c, String path){
        if(r==1 && c==1){
            System.out.println(path);
            return;
        }
        if (r>1) {
            printPath(r-1, c, path+'D');
        }
        if (c>1) {
            printPath(r, c-1, path+'R');
        }
    }

    static ArrayList<String> returnPath(int r, int c, String path){
        if(r==1 && c==1){
            ArrayList<String> p = new ArrayList<>();
            p.add(path);
            return p;
        }
        ArrayList<String> list = new ArrayList<>();
        if (r>1) {
            list.addAll(returnPath(r-1, c, path+'D'));
        }
        if (c>1) {
            list.addAll(returnPath(r, c-1, path+'R'));
        }
        return list;
    }

    static ArrayList<String> returnPathDiagnal(int r, int c, String path){
        if(r==1 && c==1){
            ArrayList<String> p = new ArrayList<>();
            p.add(path);
            return p;
        }
        ArrayList<String> list = new ArrayList<>();
        if (r>1 && c>1) {
            list.addAll(returnPathDiagnal(r-1, c-1, path+'X'));
        }
        if (r>1) {
            list.addAll(returnPathDiagnal(r-1, c, path+'D'));
        }
        if (c>1) {
            list.addAll(returnPathDiagnal(r, c-1, path+'R'));
        }
        return list;
    }
    
    static void printPathRestrictions(int r, int c, boolean[][] maze, String path){
        if(r==maze.length-1 && c==maze[0].length-1){
            System.out.println(path);
            return;
        }
        if (!maze[r][c]) {
            return;
        }
        if (r<maze.length-1) {
            printPathRestrictions(r+1, c, maze, path+'D');
        }
        if (c<maze[0].length-1) {
            printPathRestrictions(r, c+1, maze,  path+'R');
        }
    }
    public static void main(String[] args) {
        // System.out.println(returnPathDiagnal(3, 3, ""));0
        boolean[][] maze = {
            {true, true, true},
            {true, false, true},
            {true, true, true}
        };
        printPathRestrictions(0, 0, maze, "");
    }
}

