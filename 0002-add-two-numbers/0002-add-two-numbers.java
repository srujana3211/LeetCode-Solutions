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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode t1 = l1, t2 = l2;
        int curry = 0, sum;
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;
        while(t1!=null && t2!=null){
            sum = t1.val+t2.val+curry;
            curry = sum/10;
            temp.next = new ListNode(sum%10);
            temp = temp.next;
            t1 = t1.next;
            t2 = t2.next;
        }

        while(t1!=null){
            sum = t1.val+curry;
            temp.next = new ListNode(sum%10);
            curry = sum/10;
            temp = temp.next;
            t1 = t1.next;
        }

        while(t2!=null){
            sum = t2.val+curry;
            temp.next = new ListNode(sum%10);
            curry = sum/10;
            temp = temp.next;
            t2 = t2.next;
        }
        if(curry==1){
            temp.next = new ListNode(1);
        }
        return dummy.next;
    }
}