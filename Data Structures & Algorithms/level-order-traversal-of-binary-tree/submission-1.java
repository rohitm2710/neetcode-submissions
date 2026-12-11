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

    private void traverse(TreeNode root, List<List<Integer>> res, int depth){
        if(root == null) return;
        if (res.size() == depth) {
            res.add(new ArrayList());
        }
        res.get(depth).add(root.val);
        traverse(root.left,res,depth+1);
        traverse(root.right,res,depth+1);
    }

    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList();
        traverse(root, res, 0);
        return res;
    }
}
