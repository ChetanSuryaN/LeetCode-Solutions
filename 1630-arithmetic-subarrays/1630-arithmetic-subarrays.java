class Solution {
    public List<Boolean> checkArithmeticSubarrays(int[] nums, int[] l, int[] r) 
    {
        List<Boolean> ans=new ArrayList<>();
        for(int i=0;i<l.length;i++)
        {
            int start=l[i];
            int end=r[i];
            int arr[]=new int[end-start+1];
            int k=-1;
            for(int j=start;j<=end;j++)
            {
                arr[++k]=nums[j];
            }
            ans.add(check(arr));
        }
        return ans;
        
    }
    private boolean check(int nums[])
    {
        Arrays.sort(nums);
        if(nums.length<3)
        {
            return true;
        }
        int diff= nums[1]-nums[0];
        for(int i=2;i<nums.length;i++)
        {
            if(nums[i]-nums[i-1]!=diff) return false;
        }
        return true;
    }
}