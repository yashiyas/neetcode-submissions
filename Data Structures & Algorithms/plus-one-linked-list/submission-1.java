/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode plusOne(ListNode head) {
        ListNode revHead = reverseList(head);

        int add = 1;

        ListNode curr = revHead;
        ListNode prev = null;

        while(add>0 || curr != null){
            if(add > 0){
                if(curr==null){
                    curr = new ListNode();
                }
                int sum = (curr.val+add);
                curr.val = sum%10;
                add = sum/10;
            }
            if(prev != null){
                prev.next = curr;
            }
            prev = curr;
            curr = curr.next;
        }

        return reverseList(revHead);

    }

    private ListNode reverseList(ListNode node){
        if(node == null || node.next == null){
            return node;
        }

        ListNode prev = null;

        ListNode curr = node;

        while(curr != null){
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }

        return prev;
    }
}
