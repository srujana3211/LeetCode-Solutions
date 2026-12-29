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
    public void Inorder(TreeNode root, List<Integer> list){
        if(root==null) return;
        Inorder(root.left, list);
        list.add(root.val);
        Inorder(root.right, list);
        return;
    }
    public boolean findTarget(TreeNode root, int k) {
        List<Integer> list = new ArrayList<>();
        Inorder(root, list);
        int i =0, j =list.size()-1; 
        while(i<j){
            if((list.get(i)+list.get(j))==k){
                return true;
            }
            else if((list.get(i)+list.get(j))>k){
                j--;
            }
            else{
                i++;
            }
        }
        return false;
    }
}