class Solution {
    public int[][] divideArray(int[] nums, int k) 
    {
        Arrays.sort(nums);

        for(int i=1;i<nums.length;i+=3)
        {
            if(nums[i]-nums[i-1]>k||nums[i+1]-nums[i]>k||nums[i+1]-nums[i-1]>k)
            {
                return new int[0][0];
            }
        }
        int ans[][]=new int[nums.length/3][3];
        int j=0;
        for(int i=1;i<nums.length;i+=3)
        {
            ans[j][0]=nums[i-1];
             ans[j][1]=nums[i];
              ans[j][2]=nums[i+1];
              j++;

        }
        return ans;

        
    }
}