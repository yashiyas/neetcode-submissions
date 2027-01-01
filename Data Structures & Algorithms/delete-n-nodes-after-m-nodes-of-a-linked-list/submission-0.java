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
    public ListNode deleteNodes(ListNode head, int m, int n) {

        int keep = 0;
        int remove = 0;

        boolean currKeep = true;

        ListNode curr = head;
        ListNode prev = null;

        while(curr != null){
            if(keep < m && currKeep){
                keep++;
                if(prev != null){
                    prev.next = curr;
                }
                prev = curr;
                curr = curr.next;
            }else if(keep == m && currKeep){
                currKeep = false;
                keep = 0;
            }

            if(!currKeep && remove < n){
                remove++;
                curr = curr.next;
            }else if(remove == n && !currKeep){
                currKeep = true;
                remove = 0;
            }
        }

        prev.next = null;

        return head;
        
    }
}
