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
        if(head==null) return head;
        ListNode temp = head;
        int len = 0;
        while(temp!=null){
            len++;
            temp = temp.next;
        }

        k = k%len;
        if(k==0) return head;

        ListNode tail = head;
        while(tail.next != null){
            tail = tail.next;
        }

        ListNode curr = head;
        ListNode prev = null;
        for(int i =0; i<(len-k); i++){
            prev = curr;
            curr = curr.next;
        }

        prev.next = null;
        tail.next = head;

        return curr;

    }
}