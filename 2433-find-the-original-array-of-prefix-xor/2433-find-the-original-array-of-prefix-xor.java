class Solution {
    public int[] findArray(int[] pref) 
    {
        int xo=0;
        int ans[]=new int[pref.length];
        for(int i=1;i<pref.length;i++)
        {
            xo=pref[i] ^ pref[i-1];
            ans[i]=xo;
        }
        ans[0]=pref[0];
      return ans;
        
    }
}