class Solution 
{
    HashSet<Integer> set=new HashSet<>(); 
    public int distinctPrimeFactors(int[] nums) 
    {
          for(int num:nums)
          {
            helper(num);
          }     
          return set.size();
    }
    private void helper(int n)
    {
        for (int p = 2; p <= n / p; p++) {
        while (n % p == 0) {
            set.add(p);
            n /= p;
        }
    }
    
    if (n > 1) {
        set.add(n);
    }
    
    
}
    }
