import java.util.ArrayList;
import java.util.List;

public class TreePathSum {

    public TreeNode root;

    public static class TreeNode {
        private int data;
        private TreeNode left;
        private TreeNode right;
        // public int size=0;

        TreeNode(int data) {
            this.data = data;
            // this.size++;
        }
    }

    public static void preOrder(TreeNode root){
        if (root==null) return;
        System.out.println(root.data);
        preOrder(root.left);
        preOrder(root.right);
    }

    public static boolean hasPathSum(TreeNode root, int targetSum){
        if(root==null) return true;
        if(root!=null && root.left==null && root.right==null){
            if(root.data==targetSum) return true;
        }
        return hasPathSum(root.left, targetSum-root.data)||hasPathSum(root.right, targetSum-root.data);
    }

    public static List<List<Integer>> pathSum(TreeNode root, int targetSum){
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> arr = new ArrayList<>();
        pathSum(root, targetSum, ans, arr);
        return ans;
    }
    public static void pathSum(TreeNode root, int sum, List<List<Integer>> ans, List<Integer> arr){
        if(root==null) return;
        if(root.left==null && root.right==null){
            arr.add(root.data);
            if(root.data==sum){
                List<Integer> a = new ArrayList<>();
                for (int i = 0; i < arr.size(); i++) {
                    a.add(arr.get(i));
                }
                ans.add(a);
            }
            arr.remove(arr.size()-1); // backTracking
            return;
        }
        arr.add(root.data);
        pathSum(root.left, sum-root.data, ans, arr);
        pathSum(root.right, sum-root.data, ans, arr);
        arr.remove(arr.size()-1); // backTracking
    }

    
    public static void main(String[] args) {
        
    }
}
