class Solution {
    public List<Boolean> checkArithmeticSubarrays(int[] nums, int[] l, int[] r) {
        List<Boolean> ans=new ArrayList<>();
        int m=l.length;int n=nums.length;
        List<Integer> seq=new ArrayList<>();
        for(int i=0;i<m;i++){
            int start=l[i];
            int end=r[i];
            for(int j=start;j<=end;j++){
                seq.add(nums[j]);
            }
            Collections.sort(seq);
            int k=0;
            while(k<seq.size()-2){
                if(seq.get(k+1)-seq.get(k)!=seq.get(k+2)-seq.get(k+1)){
                    ans.add(false);
                    break;
                }
                k++;
            }
            if(k==seq.size()-2) ans.add(true);
            seq.clear();
        }
        return ans;
    }
}
