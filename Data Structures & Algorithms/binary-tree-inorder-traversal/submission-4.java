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
    public List<Integer> inorderTraversal(TreeNode root) {

        ArrayDeque<TreeNode> stack = new ArrayDeque();

        TreeNode node = root;

        List<Integer> ans = new ArrayList();

        while(!stack.isEmpty() || node != null){

            if(node != null){
                stack.push(node);
                node = node.left;
            }else{
                TreeNode top = stack.pop();
                ans.add(top.val);
                node = top.right;
            }

        }

        return ans;
        
    }
}