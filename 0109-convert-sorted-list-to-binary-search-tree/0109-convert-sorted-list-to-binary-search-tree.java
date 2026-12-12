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
/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public int findSize(ListNode node){
        int size=0;
        while(node!=null){
            node=node.next;
            size++;
        }
        return size;
    }
    public TreeNode helper(ListNode node){
        int size=findSize(node);
        if(size==0)return null;
        int m=(size)/2;
        ListNode head=node;
        ListNode prev=null;
        while(m!=0){
            m--;
            prev=head;
            head=head.next;
        }
        if (node == null) return null;
        if (node.next == null) return new TreeNode(node.val);
        if(prev!=null)prev.next=null;
        TreeNode treeHead=new TreeNode(head.val);
        treeHead.left=helper(node);
        treeHead.right=helper(head.next);
        return treeHead;
    }
    public TreeNode sortedListToBST(ListNode head) {
        return helper(head);
    }
}