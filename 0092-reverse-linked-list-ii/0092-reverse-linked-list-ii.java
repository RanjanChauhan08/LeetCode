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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(head==null || left==right)return head;        
        ListNode ulp=head;
        ListNode leftNode=head;
        ListNode prev=null;
        ListNode rightNode=head;
        ListNode rightNext=null;
        int lval=1;
        int rval=1;
        while(leftNode!=null && lval!=left){
            lval++;
            prev=leftNode;
            leftNode=leftNode.next;
        }
        while(rightNode!=null && rval!=right){
            rval++;
            rightNode=rightNode.next;
        }
        if(leftNode==null || rightNode==null)return head;
        if(leftNode!=head){
            prev.next=null;
        }
        rightNext=rightNode.next;
        rightNode.next=null;
        ListNode temp=leftNode;
        ListNode ntemp=temp;
        ListNode newHead=null;
        ListNode curr = leftNode;
        ListNode reversePrev = null;

        for(int i = 0; i < right-left+1; i++){
            ListNode nex = curr.next;
            curr.next = reversePrev;
            reversePrev = curr;
            curr = nex;
        }

        newHead = reversePrev;
        if(prev!=null){
            prev.next=newHead;
        }
        else{
            ulp=newHead;
        }
        ntemp.next=rightNext;
        return ulp;
    }
}