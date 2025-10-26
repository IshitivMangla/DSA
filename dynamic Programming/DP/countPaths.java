import java.util.HashMap;
import java.util.List;

public class countPaths {

    public static int countPath(List<List<String>> grid){
        return countPath(0, 0, grid, new HashMap<>());
    }

    public static int countPath(int r, int c, List<List<String>> grid, HashMap<List<Integer>, Integer> memo){
        if (r == grid.size() || c == grid.size()) {
            return 0;
        }
        if (r == grid.size()-1 && c == grid.size()-1) {
            return -1;
        }
        if (grid.get(r).get(c) == "X") {
            return 0;
        }
        List<Integer> pos = List.of(r, c);
        if (memo.containsKey(pos)) {
            return memo.get(pos);
        }
        int result = countPath(r+1, c, grid, memo) + countPath(r, c+1, grid, memo);
        memo.put(pos, result);
        return result;
    }    


    public static int maxPathSum(List<List<Integer>> grid){
        return maxPathSum(0, 0, grid, new HashMap<>());
    }

    public static int maxPathSum(int r, int c, List<List<Integer>> grid, HashMap<List<Integer>, Integer> memo){
        if (r == grid.size() || c == grid.size()) {
            return Integer.MIN_VALUE;
        }
        if (r == grid.size()-1 && c == grid.size()-1) {
            return grid.get(r).get(c);
        }
        
        List<Integer> pos = List.of(r, c);
        if (memo.containsKey(pos)) {
            return memo.get(pos);
        }
        int result = grid.get(r).get(c) + Math.max(maxPathSum(r+1, c, grid, memo) , maxPathSum(r, c+1, grid, memo));
        memo.put(pos, result);
        return result;
    }

    public static void main(String[] args) {
        
    }
}
