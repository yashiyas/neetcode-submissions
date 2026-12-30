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
    public List<Integer> postorderTraversal(TreeNode root) {

        Set<TreeNode> visited = new HashSet();

        TreeNode node = root;

        ArrayDeque<TreeNode> deque = new ArrayDeque();
        List<Integer> ans = new ArrayList();

        while(!deque.isEmpty() || node != null){
            if(node != null){
                deque.push(node);
                visited.add(node);
                node = node.left;
            }else{
                TreeNode top = deque.pop();
                if(top.right == null || visited.contains(top.right)){
                    ans.add(top.val);
                }else{
                    deque.push(top);
                    node = top.right;
                }
            }
        }

        return ans;
        
    }
}