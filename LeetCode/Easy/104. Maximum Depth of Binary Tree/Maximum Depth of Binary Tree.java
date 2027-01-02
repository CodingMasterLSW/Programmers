/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {

    private int maxHeight;
    
    public int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        maxHeight = 0;
        dfs(root, 1);
        return maxHeight;
    }

    // 2
    public void dfs(TreeNode current, int height) {
        maxHeight = Math.max(height, maxHeight); 
        if (current.left != null) { 
            dfs(current.left, height + 1);
        }

        if (current.right != null) {
            dfs(current.right, height + 1);
        }

    }
}


/**
      1
     |  \ 
    null 2 
 */