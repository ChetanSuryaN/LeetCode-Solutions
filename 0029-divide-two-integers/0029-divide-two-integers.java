class Solution {
    public int divide(int divident, int divisor) 
    {
        if(divident==divisor) return 1;

        int s=0;
        if(divident<0&&divisor>=0||(divisor<0&&divident>=0)) s=1;
         long D=divident;
         long d=divisor;
         D=Math.abs(D);
         d=Math.abs(d);
        long ans=0;
        while(D>=d)
        {
            int cnt=0;
            while(D>=(d<<cnt+1))
            {
                cnt++;
            }
            ans+=(1L<<cnt);
            D-=(d<<cnt);
        }
        if(s==1)
        {
            ans=-ans;
        }
       return (int) Math.max(Integer.MIN_VALUE, Math.min(Integer.MAX_VALUE, ans));

        
    }
}