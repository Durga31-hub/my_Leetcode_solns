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
    public int rec(TreeNode r){
            if(r==null)return Integer.MAX_VALUE;
            int l=rec(r.left);
            int ri=rec(r.right);
            int ans=Math.min(l,ri);
            if(ans==Integer.MAX_VALUE)ans=0;
            return 1+ans;
    }
    public int minDepth(TreeNode root) {
        int ans=rec(root);
        if(ans>=Integer.MAX_VALUE)ans=0;
        return ans;
    }
}