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

    Map<TreeNode, Integer> nodeHeightMap = new HashMap();
    int ans = 0;

    public int diameterOfBinaryTree(TreeNode root) {

        getHeight(root);

        return ans-1;
        
    }

    private int getHeight(TreeNode node){
        if(node == null){
            return 0;
        }

        int lHeight = getHeight(node.left);
        int rHeight = getHeight(node.right);

        ans = Math.max(ans, lHeight+rHeight+1);

        return 1+Math.max(lHeight, rHeight);
    }
}
