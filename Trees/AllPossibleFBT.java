class Solution {
    public List<TreeNode> solve(int n){
        List<TreeNode> l=new ArrayList<>();
        if(n%2==0) return l;
        if(n==1){
            TreeNode root=new TreeNode(0);
            l.add(root);
            return l;
        }
        for(int i=1;i<n;i+=2){
            List<TreeNode> leftAllFBT=solve(i);
            List<TreeNode> rightAllFBT=solve(n-i-1);
            for(TreeNode x:leftAllFBT){
                for(TreeNode y:rightAllFBT){
                    TreeNode root=new TreeNode(0);
                    root.left=x;
                    root.right=y;
                    l.add(root);
                }
            }
        }
        return l;
    }
    public List<TreeNode> allPossibleFBT(int n) {
        return solve(n);
    }
}
