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
        List<Integer> a=new ArrayList<>();
        if(root==null)return a;
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            ArrayList<Integer> x=new ArrayList<>();
            int d=q.size();
            for(int i=0;i<d;i++){
                TreeNode at=q.remove();
                x.add(at.val);
                if(at.left!=null)q.add(at.left);
                if(at.right!=null)q.add(at.right);
                if(i==d-1){
                    a.add(x.get(d-1));
                }
            }
        }
        return a;
    }
}