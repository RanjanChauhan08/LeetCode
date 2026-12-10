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
    public ListNode partition(ListNode head, int x) {
        ListNode s=new ListNode(-1);
        ListNode b=new ListNode(-1);
        ListNode sh=s;
        ListNode bh=b;
        ListNode cur=head;
        while(cur!=null){
            if(cur.val>=x){
                b.next=cur;
                cur=cur.next;
                b=b.next;
                b.next=null;
            }
            else{
                s.next=cur;
                cur=cur.next;
                s=s.next;
                s.next=null;
            }
        }
        s.next=bh.next;
        return sh.next;
    }
}