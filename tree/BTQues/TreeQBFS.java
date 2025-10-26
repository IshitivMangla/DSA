import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TreeQBFS {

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

    static List<List<Integer>> BFS(TreeNode root){
        List<List<Integer>> list = new ArrayList<>();

        if (root==null) {
            return list;
        }

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            int levelSize = q.size();
            List<Integer> current = new ArrayList<>();
            
            for(int i=0; i<levelSize; i++){
                TreeNode cuNode = q.poll();
                current.add(cuNode.data);
                if (cuNode.left!=null) {
                    q.offer(cuNode.left);
                }
                if (cuNode.right!=null) {
                    q.offer(cuNode.right);
                }
            }
            list.add(current);

        }

        return list;
    }

    static List<Double> averageOfLevels(TreeNode root){
        List<Double> list = new ArrayList<>();

        if (root==null) {
            return list;
        }

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            int levelSize = q.size();
            int sum = 0;
       
            for(int i=0; i<levelSize; i++){
                TreeNode cuNode = q.poll();
                sum += cuNode.data;
                if (cuNode.left!=null) {
                    q.offer(cuNode.left);
                }
                if (cuNode.right!=null) {
                    q.offer(cuNode.right);
                }
            }
            double averageOfLevel = sum/levelSize;
            list.add(averageOfLevel);
            
        }

        return list;
    }

    static TreeNode nextElement(TreeNode root, int key){

        if (root==null) return null;
    
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
           
            TreeNode cuNode = q.poll();
                
            if (cuNode.left!=null) {
                q.offer(cuNode.left);
            }
            if (cuNode.right!=null) {
                q.offer(cuNode.right);
            }
            if(cuNode.data==key) break;
        }
        return q.peek();
    }

    static List<Integer> rightSideView(TreeNode root){
        List<Integer> list = new ArrayList<>();
        if (root==null) {
            return list;
        }

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while(!q.isEmpty()){
            int levelSize = q.size();
       
            for(int i=0; i<levelSize; i++){
                TreeNode cuNode = q.poll();
                if (i==levelSize-1) {
                    list.add(cuNode.data);
                }
                if (cuNode.left!=null) {
                    q.offer(cuNode.left);
                }
                if (cuNode.right!=null) {
                    q.offer(cuNode.right);
                }
            }
        }
        return list;
    }

    static boolean isCousions(TreeNode root, int x, int y){
        TreeNode xx = findNode(root, x);
        TreeNode yy = findNode(root, y);

        return level(root, xx, 0) == level(root, yy, 0) && !isSibling(root, xx, yy); 
    }
    static TreeNode findNode(TreeNode root, int val){
        if (root==null) {
            return null;
        }
        if(root.data==val){
            return root;
        }
        TreeNode left = findNode(root.left, val);
        if(left!=null) return left;
        return findNode(root.right, val);
    }
    static boolean isSibling (TreeNode root, TreeNode x, TreeNode y){
        if (root==null) {
            return false;
        }
        return (root.left==x && root.right==y) || (root.left==y && root.right==x)
        || isSibling(root.left, x, y) || isSibling(root.right, x, y);
    }
    static int level(TreeNode root, TreeNode node, int initLvl){
        if (root==null) {
            return -1;
        }
        if (root==node) {
            return initLvl;
        }
        int left = level(root.left, node, initLvl+1);
        if (left!=-1) {
            return left;
        }
        return level(root.right, node, initLvl+1);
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