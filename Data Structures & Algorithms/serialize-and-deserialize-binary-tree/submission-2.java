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

public class Codec {

    private int i=0;

    private void crypt(TreeNode root, StringBuilder sb) {
        if (root == null) {
            sb.append("n,");
            return;
        }
        sb.append(root.val).append(',');
        crypt(root.left, sb);
        crypt(root.right, sb);
    }

    private TreeNode build(String[] nodes){
        if(i>=nodes.length || nodes[i].equals("n")){ 
            i++;
            return null;
        }
        TreeNode root = new TreeNode(Integer.parseInt(nodes[i]));
        i++;
        root.left = build(nodes);
        root.right = build(nodes);
        return root;
    }

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        crypt(root,sb);
        return sb.toString();
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        int n = data.length();
        if( n == 0 ) return null;
        String[] nodes = data.split(",");
        return build(nodes);
    }
}
