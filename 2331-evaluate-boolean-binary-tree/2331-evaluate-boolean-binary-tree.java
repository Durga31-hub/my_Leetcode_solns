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
    public boolean find(TreeNode r){
        if(r==null)return false;
        if(r.left==null && r.right==null){
              if(r.val==0)return false;
              return true;     
        }
        boolean lh=find(r.left);
        boolean rh=find(r.right);
        if(r.val==2)return lh||rh;
        else return lh&&rh;
    }
    public boolean evaluateTree(TreeNode root) {
        return find(root);
    }
}