public class TreeBuild {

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

    public TreeNode helper(int[] preOrder, int prelow, int prehigh, int[] inOrder, int inlow, int inhigh){
        if(prelow>prehigh) return null;
        TreeNode root = new TreeNode(preOrder[prelow]);
        int i = inlow;
        while(inOrder[i]!=preOrder[prelow]) i++;
        int leftSize = i-inlow;
        root.left = helper(preOrder, prelow+1, prelow+leftSize, inOrder, inlow, i-1);
        root.right = helper(preOrder, prelow+leftSize+1, prehigh, inOrder, i+1, inhigh);
        return root;
    }

    public TreeNode buildTree(int[] preOrder, int[] inOrder){
        int n = preOrder.length;
        return helper(preOrder, 0, n-1, inOrder, 0, n-1);
    }

    public static void main(String[] args) {
         
    }
}
