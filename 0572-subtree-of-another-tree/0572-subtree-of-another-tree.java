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
    public TreeNode find(TreeNode r,TreeNode s,List<TreeNode> li){
        if(r==null||s==null)return null;
        if(r.val==s.val){
            li.add(r);
        }
        TreeNode a=find(r.left,s,li);
        TreeNode b= find(r.right,s,li);
        if(a==null)return b;
        return a;
    }
    public boolean isEqual(TreeNode r,TreeNode t){
        if(r==null && t==null)return true;
        if(r==null||t==null)return false;
        if(r.val!=t.val)return false;
        return isEqual(r.left,t.left) && isEqual(r.right,t.right);
        }
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        TreeNode st=subRoot;
        TreeNode tar=null;
        List<TreeNode> li=new ArrayList<>();
        tar=find(root,subRoot,li);
        for(TreeNode i:li){
           if(isEqual(i,subRoot))return true;
        }
        return false;
    }
}
