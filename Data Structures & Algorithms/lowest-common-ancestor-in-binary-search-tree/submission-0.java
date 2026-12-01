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
    private class Node{
        TreeNode node;
        Node next;
        public Node(TreeNode node){
            this.node = node;
            this.next = null;
        }
    }

    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        Node pathP = new Node(null);
        Node pathQ = new Node(null);

        traverse(pathP, root, p);
        traverse(pathQ, root, q);

        TreeNode res = pathP.node;
        while(pathP!=null && pathQ!=null){
            if(pathP.node!=pathQ.node){
                return res;
            }
            res=pathP.node;
            pathP = pathP.next;
            pathQ = pathQ.next;
        }
        return res;
    }

    private boolean traverse(Node path, TreeNode root, TreeNode target){
        if(root==null)
            return false;
        if(root==target){
            Node node = new Node(target);
            path.next = node;
            return true;
        }
        Node node = new Node(root);
        path.next = node;
        if(traverse(path.next, root.left, target))
            return true;
        if(traverse(path.next, root.right, target))
            return true;
        path.next = null;
        return false;
    }
}
