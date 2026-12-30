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
    public boolean twoSumBSTs(TreeNode root1, TreeNode root2, int target) {

        List<Integer> inorder1 = getInorder(root1);
        List<Integer> inorder2 = getInorder(root2);

        int i=0;
        int j= inorder2.size()-1;

        while(i<inorder1.size() && j>=0){
            int curr = inorder1.get(i) + inorder2.get(j);

            if(curr == target){
                return true;
            }

            if(curr > target){
                j--;
            }else{
                i++;
            }
        }

        return false;



        
    }

    private List<Integer> getInorder(TreeNode node){
        List<Integer> ans = new ArrayList();

        Deque<TreeNode> stack = new ArrayDeque();

        stack.push(node);

        Set<TreeNode> visited = new HashSet();

        visited.add(node);


        while(!stack.isEmpty()){
            TreeNode top = stack.pop();

            if(top.left != null && !visited.contains(top.left)){
                stack.push(top);
                visited.add(top.left);
                stack.push(top.left);
            }else{
                ans.add(top.val);
                if(top.right != null && !visited.contains(top.right)){
                    stack.push(top.right);
                    visited.add(top.right);
                }
            }


        }

        return ans;


    }
}
