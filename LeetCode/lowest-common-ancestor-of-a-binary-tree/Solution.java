import java.util.*;
class Solution {

    TreeNode ans;
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        ans = null;
        didFindTarget(root, p, q);
        return ans;
    }

    private int didFindTarget(TreeNode n, TreeNode p , TreeNode q) {
        
        int count = 0;

        if(n.val == p.val || n.val == q.val) {
            count++;
        }
        if(n.left != null) {
            count += didFindTarget(n.left, p, q);
        }
        if(n.right != null) {
            count += didFindTarget(n.right,p,q);
        }

        if(count == 2) {
            if(ans == null) {
                ans = n;
            }
        }

        return count;
    }
}
