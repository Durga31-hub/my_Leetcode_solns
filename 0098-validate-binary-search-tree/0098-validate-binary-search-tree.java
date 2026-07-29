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
   public ArrayList<Integer> l=new ArrayList<>();
   public void inorder(TreeNode r){
    if(r==null){
        return;
    }
    inorder(r.left);
    l.add(r.val);
    inorder(r.right);
   }
    public boolean isValidBST(TreeNode root) {
        inorder(root);
        for(int i=0;i<l.size()-1;i++){
            if(l.get(i)>=l.get(i+1))return false;
        }
        return true;
    }
}