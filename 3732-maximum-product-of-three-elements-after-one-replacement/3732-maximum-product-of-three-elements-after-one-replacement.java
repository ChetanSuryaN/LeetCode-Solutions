class Solution {
    public long maxProduct(int[] nums) 
    {
        long max1,max2,min1,min2;
        max1=max2=Integer.MIN_VALUE;
        min1=min2=Integer.MAX_VALUE;
        for(int num:nums)
        {
            if(num>=max1)
            {
                max2=max1;
                max1=num;
            }
            else if(num>max2)
            {
                max2=num;
            }
            if(num<=min1)
            {
                min2=min1;
                min1=num;
            }
            else if(num<min2)
            {
                min2=num;
            }
        } 
        long p1=min1*min2;
        long p2=max1*max2;
        long p3=Math.max(Math.abs(max1*min1),p2);
        return Math.max(p1,p3)*100000;
              
    }
}