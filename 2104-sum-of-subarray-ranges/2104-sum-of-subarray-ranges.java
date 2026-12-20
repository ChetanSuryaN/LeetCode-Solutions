class Solution {
    public long subArrayRanges(int[] nums) 
    {
        long count=0;
        for(int i=0;i<nums.length;i++)
        {
            for(int j=i+1;j<=nums.length;j++)
            {
                count+=helper(nums,i,j);
            }
        }
        return count;
    }
    private long helper(int nums[],int k,int j)
    {
        int max=Integer.MIN_VALUE;
        int min=Integer.MAX_VALUE;
        for(int i=k;i<j;i++)
        {
            max=Math.max(max,nums[i]);
            min=Math.min(nums[i],min);
        }
        return max-min;
    }
}