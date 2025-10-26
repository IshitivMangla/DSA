public class maxAreaOfIsland {

    public static int maxArea(int[][] grid){
        if (grid==null || grid.length==0) {
            return 0;
        }
        int maxArea = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if (grid[i][j]==1) {
                    int area = dfs(grid, i, j);
                    maxArea = Math.max(maxArea, area);
                }
            }
        }
        return maxArea;
    }

    public static int dfs(int[][] grid, int i, int j){
        if (i < 0 || i >= grid.length) {
            return 0;
        }
        if (j < 0 || j >= grid[i].length) {
            return 0;
        }
        if (grid[i][j] == 0) {
            return 0;
        }
        grid[i][j] = 0;
        int area = 1;
        area += dfs(grid, i-1, j); // left
        area += dfs(grid, i+1, j); // right
        area += dfs(grid, i, j-1); // up
        area += dfs(grid, i, j+1); // down
        return area;
    }

    public static void main(String[] args) {
        
    }
}