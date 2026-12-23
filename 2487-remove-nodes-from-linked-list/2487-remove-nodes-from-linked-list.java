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
    public ListNode removeNodes(ListNode head) 
    {
        head=reverseList(head);
        int max=head.val;
        ListNode dummy=new ListNode();
        dummy.next=head;

        ListNode curr=head.next;
        head.next=null;
        while(curr!=null)
        {
            if(curr.val>=max)
            {
                head.next=new ListNode(curr.val);
                head=head.next;
                max=curr.val;
            }
            curr=curr.next;
        }
        return reverseList(dummy.next);
        
        
    }
    public ListNode reverseList(ListNode head) {
        if (head == null) {
            return head;
        }
        ListNode prev = null;
        ListNode curr = head;
        ListNode next = curr.next;
        while (curr != null) {
            ListNode temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        return prev;

    }
}