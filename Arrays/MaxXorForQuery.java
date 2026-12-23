class Solution {
    public int[] getMaximumXor(int[] nums, int maximumBit) {
        int n=nums.length;
        int maxXor=(int)Math.pow(2,maximumBit)-1;
        int xor=0;
        int[] ans=new int[n];
        for(int i=0;i<n;i++){
            xor=xor^nums[i];
        }
        for(int i=0;i<n;i++){
            ans[i]=xor^maxXor;
            xor=xor^nums[n-i-1];
        }
        return ans;
    }
}
