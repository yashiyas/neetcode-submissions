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
    public int closestValue(TreeNode root, double target) {

        int ans = root.val;

        TreeNode node = root;

        while(node != null){
            double currDiff = Math.abs(target - node.val);
            double diff = Math.abs(target - ans);

            if (currDiff < diff || (currDiff == diff && node.val < ans)) {
    ans = node.val;
}

            if(target > node.val){
                node = node.right;
            }else{
                node = node.left;
            }
        }

        return ans;
        
    }
}
