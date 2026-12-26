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
    public ListNode rotateRight(ListNode head, int k) {
        ListNode dummy = new ListNode(-1);
        if(head==null || k==0) return head;
        ListNode tail = null;
        ListNode t = head;
        int n=0;
        while(t!=null){
            if(t.next==null) tail = t;
            t = t.next;
            n++;
        }
        k = k%n;
        if(k==0) return head;
        int len = n-k;
        t = head;
        while(len>1){
            len--;
            t = t.next;
        }
        dummy.next = t.next;
        tail.next = head;
        t.next = null;
        return dummy.next;
    }
}