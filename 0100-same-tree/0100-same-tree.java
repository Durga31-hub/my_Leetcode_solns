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
    public boolean isEqu(TreeNode a,TreeNode b){
        if(a==null && b==null)return true;
        if(a==null||b==null)return false;
        if(a.val!=b.val)return false;
        return isEqu(a.left,b.left) && isEqu(a.right,b.right);
    }
    public boolean isSameTree(TreeNode p, TreeNode q) {
        return isEqu(p,q);
    }
}