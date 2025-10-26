import java.util.ArrayList;
import java.util.List;

public class TreeZigZagLvl {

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

    public static int height(TreeNode root){
        if (root==null) return 0;
        if (root.left==null && root.right==null) return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }

    public static void nthLevel(TreeNode root, int n, List<Integer> arr){
        if (root==null) {
            return;
        }
        if (n==1){
            arr.add(root.data);
            return;
        }
        nthLevel(root.left, n-1, arr);
        nthLevel(root.right, n-1, arr);
    }
    public static void nthLevelR(TreeNode root, int n, List<Integer> arr){
        if (root==null) {
            return;
        }
        if (n==1){
            arr.add(root.data);
            return;
        }
        nthLevelR(root.right, n-1, arr);
        nthLevelR(root.left, n-1, arr);
    }

    public List<List<Integer>> zigZagLevelOrder(TreeNode root){
        List<List<Integer>> ans = new ArrayList<>();
        int level = height(root)+1;
        if(root==null) return ans;
        for(int i = 0; i<level; i++){
            List<Integer> arr = new ArrayList<>();
            if(i%2!=0) nthLevel(root, i, arr);
            else nthLevelR(root, i, arr);
            ans.add(arr);
        }
        return ans;
    }
    public static void main(String[] args) {
        
    }
}
