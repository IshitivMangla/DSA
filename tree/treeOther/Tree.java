public class Tree {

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
    public static void inOrder(TreeNode root){
        if (root==null) return;
        inOrder(root.left);
        System.out.println(root.data);
        inOrder(root.right);
    }
    public static void postOrder(TreeNode root){
        if (root==null) return;
        postOrder(root.left);
        postOrder(root.right);
        System.out.println(root.data);
    }
    
    public static int height(TreeNode root){
        if (root==null) return 0;
        if (root.left==null && root.right==null) return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }

    public static int size(TreeNode root){
        if (root==null) return 0;
        return 1 + size(root.left) + size(root.right);
    }

    public static int sum(TreeNode root){
        if (root==null) return 0;
        return root.data + sum(root.left) + sum(root.right);
    }

    public static int max(TreeNode root){
        if (root==null) return Integer.MIN_VALUE;
        return Math.max(root.data, Math.max(max(root.left), max(root.right)));
    }

    public static void display(TreeNode root){
        if (root==null) return;
        System.out.print(root.data+" -> ");

        if (root.left!=null) System.out.print(root.left.data+" ");
        else System.out.print("n ");
        if (root.right!=null) System.out.print(root.right.data);
        else System.out.print("n ");

        System.out.println();
        display(root.left);
        display(root.right);
    }

    // public int size(){
    //     return this.size;
    // }

    public static void main(String[] args) {
        Tree tree = new Tree();
        TreeNode a = new TreeNode(10);
        TreeNode b = new TreeNode(20);
        TreeNode c = new TreeNode(30);
        TreeNode d = new TreeNode(40);
        TreeNode e = new TreeNode(50);
        TreeNode f = new TreeNode(60);
        TreeNode g = new TreeNode(70);

        tree.root = a;
        a.left = b;
        a.right = c;
        b.left = d;
        b.right = e;
        c.left = f;
        c.right = g;

        display(tree.root);
        System.out.println(sum(tree.root));
        System.out.println(max(tree.root));
    }
}