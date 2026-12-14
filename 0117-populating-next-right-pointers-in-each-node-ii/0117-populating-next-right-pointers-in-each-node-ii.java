/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/
class pair{
    Node node;
    int level;
    pair(Node node,int level){
        this.node=node;
        this.level=level;
    }
}
class Solution {
    public Node connect(Node root) {
        if(root==null ||(root.left==null && root.right==null))return root;
        Queue<pair>queue=new LinkedList<>();
        queue.add(new pair(root,0));
        int level=0;
        Node prev=null;
        while(!queue.isEmpty()){
            pair p=queue.poll();
            Node cur=p.node;
            if(level!=p.level){
                level=p.level;
                cur.next=null;
            }
            else{
                cur.next=prev;
            }
            if(cur.right!=null){
                queue.add(new pair(cur.right,p.level+1));
            }
            if(cur.left!=null){
                queue.add(new pair(cur.left,p.level+1));
            }
            prev=cur;
        }
        return root;
    }
}