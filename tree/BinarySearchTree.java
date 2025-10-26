public class BinarySearchTree {
    private static TreeNode root;

    public class TreeNode{
        private int data;
        private TreeNode left;
        private TreeNode right;

        public TreeNode(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    public TreeNode insert(TreeNode root, int value){
        if(root==null){
            root = new TreeNode(value);
            return root;
        }
        if(value<root.data){
            root.left = insert(root.left, value);
        }
        else{
            root.right = insert(root.right, value);
        }
        return root;
    }
    public void insert(int value){
        root = insert(root, value);
    }
    // public TreeNode find(TreeNode root, int value){
    //     if(root==null || root.data==value){
    //         return root;
    //     }
    //     if(value<root.data){
    //         return find(root.left, value);
    //     }
    //     else{
    //         return find(root.right, value);
    //     }
    // }
    public static boolean find(int value){
        return find(root, value);
    }
    public static boolean find(TreeNode root, int value){
        if(root.data==value){
            return true;
        }
        if(value<root.data){
            boolean search = find(root.left, value);
            return search==true;
        }
        else{
            boolean search = find(root.right, value);
            return search==true;
        }
    }
    public boolean isValid(TreeNode root, long min, long max){
        if(root==null){
            return true;
        }
        if(root.data <= min || root.data >= max){
            return false;
        }
        boolean left = isValid(root, min, root.data);
        if(left){
            boolean right = isValid(root, root.data, max);
            return right;
        }
        return false;
    }
    // public static boolean validate(){
    //     return validate(root);
    // }
    // public static boolean validate(TreeNode root){
    //     boolean result;
    //     if(root==null){
    //         return true;
    //     }
    //     if(root.left==null || root.right==null){
    //         return true;
    //     }
    //     if(root.left.data<root.data){
    //         result = true;
    //     }
    //     else if(root.right.data>root.data){
    //         result = true;
    //     }
    //     else{
    //         result = false;
    //     }
    //     boolean leftResult = validate(root.left);
    //     boolean rightResult = validate(root.right);
    //     if(result==leftResult==rightResult==true){
    //         return true;
    //     }
    //     else{
    //         return false;
    //     }
    // }

    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();
        bst.insert(10);
        bst.insert(20);
        bst.insert(5);
        bst.insert(1);
        bst.insert(8);
        bst.insert(20);
        bst.insert(15);
        bst.insert(25);

        
        if(find(10)){System.out.println("Found");}

        // if(validate(root)){System.out.println("Yess");}
    }
}
