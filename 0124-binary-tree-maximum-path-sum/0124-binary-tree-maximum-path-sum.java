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
    public int maxPathSum(TreeNode root) {
        int maxi[] = new int[1];
        maxi[0]=Integer.MIN_VALUE;
        maxPathDown(root,maxi);
        return maxi[0];
    }
    public int maxPathDown(TreeNode node , int maxi[]){
         if(node==null){
            return  0;
        }

        int leftSum=Math.max(0,maxPathDown(node.left,maxi));
        int rightSum=Math.max(0,maxPathDown(node.right,maxi));
        maxi[0]=Math.max(maxi[0], leftSum + rightSum + node.val);

        return Math.max(leftSum,rightSum)+node.val;

    }
       
        
    
}