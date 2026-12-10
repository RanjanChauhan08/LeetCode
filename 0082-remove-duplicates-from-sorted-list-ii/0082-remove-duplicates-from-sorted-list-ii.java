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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode temp=new ListNode(-1);
        ListNode headTemp=temp;
        ListNode cur=head;
        while(cur!=null){
            if(cur.next!=null && cur.val==cur.next.val){
                int value=cur.val;
                while(cur!=null && cur.val==value){
                    cur=cur.next;
                }
            }
            else{
                temp.next=cur;
                temp=temp.next;
                cur=cur.next;
                temp.next=null;
            }
        }
        return headTemp.next;
    }
}