class Solution {
    public long[] findPrefixScore(int[] nums) 
    {
        long sum=0;
        int max=nums[0];
        long ans[]=new long[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            max=Math.max(max,nums[i]);
            sum=sum+nums[i]+max;
            ans[i]=sum;
        }
        return ans;
        
    }
}