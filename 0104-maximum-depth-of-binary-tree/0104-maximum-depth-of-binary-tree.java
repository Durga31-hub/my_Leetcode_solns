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
    public int md;
    public void rec(TreeNode r,int d){
        if(r==null){
            md=Math.max(md,d);
            return;
        }
        rec(r.left,d+1);
        rec(r.right,d+1);
    }
    public int maxDepth(TreeNode root) {
       md=0;
       rec(root,0);
       return md;
    }
}