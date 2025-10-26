public class BST {

    public static class TreeNode {
        private int data;
        private TreeNode left;
        private TreeNode right;

        TreeNode(int data) {
            this.data = data;
        }
    }
    public static void preOrder(TreeNode root){
        if (root==null) return;
        System.out.println(root.data);
        preOrder(root.left);
        preOrder(root.right);
    }

    public static void insertBst(TreeNode root, int n){
        if(root==null){
            root = new TreeNode(n);
            return;
        }
        if (root.data>n) {
            if(root.left==null) root.left = new TreeNode(n);
            else insertBst(root.left, n);
        }
        else if (root.data<n) {
            if(root.right==null) root.right = new TreeNode(n);
            else insertBst(root.right, n);
        }
    }

    public static TreeNode searchBst(TreeNode root, int n){
        if(root==null) return null;
        if(root.data==n) return root;
        else if(root.data>n) return searchBst(root.left, n);
        else return searchBst(root.right, n);
    }

    public static void main(String[] args) {
        
    }
}