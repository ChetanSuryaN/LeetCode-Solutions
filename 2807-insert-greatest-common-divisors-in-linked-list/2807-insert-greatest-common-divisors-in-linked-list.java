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
    public ListNode insertGreatestCommonDivisors(ListNode head) 
    {
        ListNode curr=head;
        while(curr.next!=null)
        {
            ListNode temp=new ListNode(gcd(curr.val,curr.next.val));
            temp.next=curr.next;
            curr.next=temp;
            curr=curr.next.next;
        }
        return head;
        
    }
    private int gcd(int num1,int num2)
    {
        for(int i=Math.min(num1,num2);i>=1;i--)
        {
            if(num1%i==0&&num2%i==0)
            {
                return i;
            }
        }
        return 1;
    }
}