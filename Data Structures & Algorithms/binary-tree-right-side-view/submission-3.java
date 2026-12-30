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
    public List<Integer> rightSideView(TreeNode root) {

        Deque<TreeNode> deque = new ArrayDeque();

        

        List<Integer> ans = new ArrayList();

        if(root == null){
            return ans;
        }

        deque.push(root);

        while(!deque.isEmpty()){

            int size = deque.size();

            ans.add(deque.peekLast().val);

            for(int i=0; i<size; i++){
                TreeNode top = deque.pollFirst();

                if(top.left != null){
                    deque.addLast(top.left);
                }

                if(top.right != null){
                    deque.addLast(top.right);
                }
            }

        }

        return ans;
        
    }
}
