class Solution {
    public boolean checkSubarraySum(int[] nums, int k) 
    {
        HashSet<Integer> set=new HashSet<>();
        int sum=0;
        if(nums.length<2) return false;
        int prev1=nums[0]%k;
        int prev2=0;
        
        sum=prev1;
        set.add(0);
        for(int i=1;i<nums.length;i++)
        {
            sum+=nums[i];
            sum%=k;
            if(set.contains(sum)) return true;
            set.add(prev2);
            prev2=prev1;
            prev1=sum;
            
        }
        
          if(set.contains(sum)) return true;
          
           return false;     
    }
}