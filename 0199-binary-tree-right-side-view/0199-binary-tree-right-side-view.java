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
    public List<Integer> rightSideView(TreeNode root) {
        Queue<TreeNode> q=new LinkedList<>();
        List<List<Integer>> x=new ArrayList<>();
        List<Integer> ans=new ArrayList<>();
        q.add(root);
        if(root==null)return ans;
        while(!q.isEmpty()){
           List<Integer> y=new ArrayList<>();
           int n=q.size();
           for(int i=0;i<n;i++){
            TreeNode t=q.remove();
            y.add(t.val);
            if(t.left!=null)q.add(t.left);
            if(t.right!=null)q.add(t.right);
        }
        x.add(y);
    }
    for(List<Integer> li:x){
        ans.add(li.get(li.size()-1));
    }
    return ans;
    }
}
