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
    public List<Integer> preorderTraversal(TreeNode root) {

        List<Integer> ans = new ArrayList();

        TreeNode node = root;

        ArrayDeque<TreeNode> stack = new ArrayDeque();

        while(!stack.isEmpty() || node != null){

            if(node != null){
                ans.add(node.val);
                stack.push(node);
                node = node.left;
            }else{
                TreeNode top = stack.pop();
                if(top.right != null){
                    node = top.right;
                }
            }

        }

        return ans;
        
    }
}