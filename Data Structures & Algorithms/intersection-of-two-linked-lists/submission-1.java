/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) 
    {
        ArrayDeque<ListNode> stackA = new ArrayDeque();
        ArrayDeque<ListNode> stackB = new ArrayDeque();

        ListNode curr = headA;

        while(curr != null){
            stackA.push(curr);
            curr = curr.next;
        }

        curr = headB;

        while(curr != null){
            stackB.push(curr);
            curr = curr.next;
        }

        ListNode prev = null;

        while(stackA.peek() == stackB.peek()){
            prev = stackA.peek();
            stackA.pop();
            stackB.pop();
        }

        return prev;
    }
}