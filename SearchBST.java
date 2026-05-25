package BinarySearchTree;

class TreeNode{
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int x){
         val = x;
         left = null;
         right = null;
    }
}
class Solution{

    TreeNode searchBST(TreeNode root,int target){
      while(root != null && root.val != target){
          if(target < root.val){
              root = root.left;
          }
          else {
                root = root.right;
            }
      }
      return root;
}

}

public class SearchBST {
    public static void main(String[] args) {
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(7);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);

        Solution obj = new Solution();
        TreeNode result = obj.searchBST(root, 2);

        if (result != null)
            System.out.println("Node found: " + result.val);
        else
            System.out.println("Node not found");
    }
}
