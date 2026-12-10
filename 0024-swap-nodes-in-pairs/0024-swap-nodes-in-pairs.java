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
    public ListNode helper(ListNode node){
        if(node==null || node.next==null)return node;
        ListNode slow=node;
        ListNode fast=node.next;
        ListNode last=node.next.next;
        fast.next=slow;
        slow.next=helper(last);
        return fast;
    }
    public ListNode swapPairs(ListNode head) {
        return helper(head);
    }
}