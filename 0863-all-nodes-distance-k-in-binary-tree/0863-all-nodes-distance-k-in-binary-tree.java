/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Pair{
    TreeNode node;
    int dist;
    Pair(TreeNode node, int dist){
        this.node = node;
        this.dist = dist;
    }
}
class Solution {
    public void dfs(TreeNode root, Map<TreeNode, TreeNode> parent, TreeNode p){
        if(root==null) return;
        dfs(root.left, parent, root);
        parent.put(root, p);
        dfs(root.right, parent, root);
        return;
    }
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        Map<TreeNode, TreeNode> parent = new HashMap<>();
        dfs(root, parent, null);
        Queue<Pair> q = new LinkedList<>();
        List<Integer> ans = new ArrayList<>();
        int vis[] = new int[501];
        q.add(new Pair(target, 0));
        vis[target.val] = 1;
        while(!q.isEmpty()){
            Pair p = q.remove();
            TreeNode node = p.node;
            if(p.dist==k){
                ans.add(node.val);
                continue;
            }
            if(node.left!=null && vis[node.left.val]!=1){
                vis[node.left.val]=1;
                q.add(new Pair(node.left, p.dist+1));
            }
            if(node.right!=null && vis[node.right.val]!=1){
                vis[node.right.val]=1;
                q.add(new Pair(node.right, p.dist+1));
            }
            if(parent.get(node)!=null && vis[parent.get(node).val]!=1){
                vis[parent.get(node).val]=1;
                q.add(new Pair(parent.get(node), p.dist+1));
            }
        }
        return ans;
    }
}