public class Connectnext {
    public static class TreeNode {
        private int data;
        private TreeNode left;
        private TreeNode right;
        private TreeNode next;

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

    public TreeNode connect(TreeNode root){
        if (root==null) {
            return null;
        }
        TreeNode leftMost = root;
        while (leftMost!=null) {
            TreeNode current = leftMost;
            while (current!=null) {
                current.left.next=current.right;
                if (current.next!=null) {
                    current.right.next = current.next.left;
                }
                current=current.next;
            }
            leftMost=leftMost.left;
        }
        return root;
    }
}
