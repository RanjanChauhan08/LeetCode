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
    public void reorderList(ListNode head) {
        Stack<ListNode>st=new Stack<>();
        ListNode slow=head;
        ListNode prev=null;
        ListNode fast=head.next;
        while(fast!=null){
            prev=slow;
            slow=slow.next;
            fast=fast.next;
            if(fast!=null)fast=fast.next;
        }
        if(prev!=null){
            prev.next=null;
        }
        while(slow!=null){
            ListNode n=slow.next;
            slow.next=null;
            st.push(slow);
            slow=n;
        }
        ListNode temp=head;
        while(!st.isEmpty()){
            ListNode cur=st.pop();
            ListNode nex=null;
            if(temp!=null)nex=temp.next;
            if(temp!=null){
                temp.next=cur;
            }
            cur.next=nex;
            if(nex==null){
                temp=cur;
            }
            else{
                temp=nex;
            }
        }
        if(!st.isEmpty()){
            ListNode n=st.pop();
            temp.next=n;
        }
    }
}