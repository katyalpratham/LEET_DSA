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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        Queue<TreeNode> q1 = new LinkedList<>();
        Queue<TreeNode> q2 = new LinkedList<>();

        q1.add(p);
        q2.add(q);

        while(!q1.isEmpty() && !q2.isEmpty()){
            TreeNode a = q1.poll();
            TreeNode b = q2.poll();

            if (a == null && b == null) {
                continue;
            }

                        if (a == null || b == null) {
                return false;
            }

            // Compare node values
            if (a.val != b.val) {
                return false;
            }

            // Add left children
            q1.add(a.left);
            q2.add(b.left);

            // Add right children
            q1.add(a.right);
            q2.add(b.right);
        




        }
        
return q1.isEmpty() && q2.isEmpty();
       }
}