public class TreeFalttern {

    public TreeNode root;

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

    public static void flattern(TreeNode root){
        TreeNode curr = root;
        while(curr!=null){
            if (curr.left!=null) {
                TreeNode temp = curr.left;
                while (temp.right!=null) {
                    temp=temp.right;
                }
                temp.right = curr.right;
                curr.right = curr.left;
                curr.left=null;            
            }
            curr=curr.right;
        }
    }
    public static void main(String[] args) {
        
    }
}
