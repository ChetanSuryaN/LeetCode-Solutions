class Solution {
    public long zeroFilledSubarray(int[] nums) 
    {
        long ans=0;
        long streak=0;

        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]!=0)
            {
                streak=0;
            }
            else
            {
                streak++;
            }
            ans+=streak;
        }
        return ans;
        
    }
}