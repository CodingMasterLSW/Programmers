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
    public boolean isValidBST(TreeNode root) {
        return dfs(root, Integer.MIN_VALUE-10L, Integer.MAX_VALUE+10L);
    }

    // 2
    public boolean dfs(TreeNode current, long min, long max) {
        if (current == null) {
            return true;
        }

        if (current.val <= min || current.val >= max) {
            return false;
        }

        // left side 
        if (!dfs(current.left, min, current.val)) {
            return false;
        }

        // right side 
        if (!dfs(current.right, current.val, max)) {
            return false;
        }
        return true;
    }
}

/** 
Number 3) all Node must be binary search trees

ex 1)

    10 
    / \ 
   1  12                   This is bst but 
     / 
     8                  This is not bst because last node (8) must be smaller than 12 
                        and must bigger than 10. 
*/

/**
start node = 10, 

left side must smaller than 10, 
-??? < x < 10 

right side mutt bigger than 10
10 < x < infinity 

 */


/**
      2
     /  \
    1   3  
 */