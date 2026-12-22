class Solution {
    public int longestContinuousSubstring(String s) 
    {
        int ans=1;
        int start=0;
        for(int i=1;i<s.length();i++)
        {
            if(s.charAt(i)-s.charAt(i-1)!=1)
            {
                start=i;
            }
            ans=Math.max(ans,i-start+1);
        }
        return ans;
    }
}