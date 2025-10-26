public class TreeQDFS {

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

    public static int height(TreeNode root){
        if (root==null) return 0;
        if (root.left==null && root.right==null) return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }

    public static int diameter(TreeNode root){
        if (root==null){
            return 0;
        }
        if (root.left==null && root.right==null) {
            return 0;
        }
        int left = diameter(root.left);
        int right = diameter(root.right);

        int mid = height(root.left)+height(root.right);

        if (root.left!=null) mid++;
        if (root.right!=null) mid++;
        
        return Math.max(left, Math.max(right, mid));
    }

    public static int maxDepth(TreeNode root){
        if (root==null) {
            return 0;
        }
        int left = maxDepth(root.left);
        int right = maxDepth(root.right);
        int depth = Math.max(left, right) + 1;
        return depth;
    }

    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q){
        if (root==null) {
            return null;
        }
        if (root==p || root==q){
            return root;
        }
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);
        if (left!=null & right!=null) {
            return root;
        }
        return left == null ? right : left;
    }
}
