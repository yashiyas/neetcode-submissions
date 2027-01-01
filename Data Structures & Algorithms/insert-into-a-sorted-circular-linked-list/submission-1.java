/*
// Definition for a Node.
class Node {
    public int val;
    public Node next;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _next) {
        val = _val;
        next = _next;
    }
};
*/

class Solution {
    public Node insert(Node head, int insertVal) {

        if(head == null){
            head = new Node(insertVal);
            head.next = head;
            return head;
        }

        Node prev = head;
        Node curr = head.next;

        while(true){

            if(insertVal >= prev.val && insertVal <= curr.val){
                break;
            }

            if(prev.val > curr.val){
                if(insertVal > prev.val || insertVal < curr.val){
                    break;
                }
            }

            prev = curr;
            curr = curr.next;

            if(curr == head){
                break;
            }

        }

        prev.next = new Node(insertVal);
        prev.next.next = curr;

        return head;
        
    }
}
