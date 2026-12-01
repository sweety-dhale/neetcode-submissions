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
        TreeNode val;
        int level;
        public Node(TreeNode v, int l){
            val = v;
            level = l;
        }
    }

    public List<List<Integer>> levelOrder(TreeNode root) {
        if(root==null)
            return new ArrayList<>();

        Queue<Node> q = new ArrayDeque<>();
        q.offer(new Node(root, 0));
        List<List<Integer>> res = new ArrayList<>();
        int d=0;
        res.add(new ArrayList<>());

        while(!q.isEmpty()){
            Node node = q.poll();
            TreeNode tn = node.val;
            if(d<node.level){
                res.add(new ArrayList<>());
                d++;
            }
            res.get(d).add(node.val.val);
            if(tn.left!=null){
                q.offer(new Node(tn.left, d+1));
            }
            if(tn.right!=null){
                q.offer(new Node(tn.right, d+1));
            }
        }
        return res;
    }
}
