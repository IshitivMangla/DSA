import java.util.ArrayList;
import java.util.List;

public class TreeQue {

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

    public static int diameter(TreeNode root){
        if (root==null) return 0;
        if (root.left==null && root.right==null) return 0;
        int left = diameter(root.left);
        int right = diameter(root.right);
        int mid = height(root.left)+height(root.right);
        if (root.left!=null) mid++;
        if (root.right!=null) mid++;
        return Math.max(left, Math.max(right, mid));
    }

    public static boolean isBalanced(TreeNode root){
        if (root==null) return true;

        int left = height(root.left);
        if (root.left!=null) left++;
        int right = height(root.right);
        if (root.right!=null) right++;

        int diff = left-right;
        if (diff<0) diff = -diff;
        if (diff>1) return false;

        return isBalanced(root.left) && isBalanced(root.right);
    }

    public static boolean isSame(TreeNode node1, TreeNode node2){
        if(node1==null && node2==null) return true;
        if(node1==null || node2==null) return false;
        if(node1.data!=node2.data) return false;
        return isSame(node1.left, node2.left) && isSame(node1.right, node2.right);
    }

    public static void binaryTreePath(TreeNode root, List<String> ans, String s){
        if(root==null) return;
        if (root.left==null && root.right==null){
            s+=root.data;
            ans.add(s);
            return;
        }
        binaryTreePath(root.left, ans, s+root.data+"->");
        binaryTreePath(root.right, ans, s+root.data+"->");
    }
    public static List<String> binaryTreePath(TreeNode root){
        List<String> arr = new ArrayList<>();
        binaryTreePath(root, arr, "");
        return arr;
    }

    public static boolean contains(TreeNode root, TreeNode node){
        if(root==null) return false;
        if(root==node) return true;
        return contains(root.left, node) || contains(root.right, node);
    }
    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q){
        if(p==q) return p;
        if(p==root || q==root) return root;
        boolean leftp = contains(root.left, p);
        boolean rightq = contains(root.right, q);
        if(leftp && rightq || (!leftp && !rightq)) return root;
        if (leftp && !rightq) lowestCommonAncestor(root.left, p, q);
        if (!leftp && rightq) lowestCommonAncestor(root.right, p, q);
        return root;
    }

    public static void main(String[] args) {
        
    }
}
