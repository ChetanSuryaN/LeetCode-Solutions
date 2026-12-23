class Solution {
    public boolean sumOfNumberAndReverse(int num) 
    {
        for(int i=0;i<=num;i++)
        {
            if(i+rev(i)==num)
            {
                return 1==1;
            }
        }
        return 1!=1;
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