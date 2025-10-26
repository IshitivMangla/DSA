public class TreeQue2 {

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

    public static boolean isSame(TreeNode node1, TreeNode node2){
        if(node1==null && node2==null) return true;
        if(node1==null || node2==null) return false;
        if(node1.data!=node2.data) return false;
        return isSame(node1.left, node2.left) && isSame(node1.right, node2.right);
    }

    public static TreeNode invertTree(TreeNode root){
        if(root==null) return root;
        TreeNode l = root.left;
        TreeNode r = root.right;
        root.right = invertTree(l);
        root.left = invertTree(r);
        return root;
    }

    public static boolean isSymmetric(TreeNode root){
        if(root==null) return true;
        root.left = invertTree(root.left);
        return isSame(root.left, root.right);
    }


    public static void main(String[] args) {
        
    }
}
