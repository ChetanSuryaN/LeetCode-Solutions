class Solution {
    public int countDistinctIntegers(int[] nums) 
    {
       
        HashSet<Integer> set=new HashSet<>();
        for(int num:nums) set.add(num);
         int t=0;
        for(int num:nums) set.add(rev(num)) ;

        return set.size();
        
    }
    private int rev(int num)
    {
        int ans=0;
        while(num>0)
        {
            ans=ans*10+num%10;
            num/=10;
        }
        return ans;
    } 
}