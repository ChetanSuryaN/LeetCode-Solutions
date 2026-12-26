class Solution {
    public int[] xorQueries(int[] arr, int[][] queries) 
    {
        int pref[]=new int[arr.length];
        pref[0]=arr[0];
        for(int i=1;i<arr.length;i++)
        {
            pref[i]=pref[i-1] ^ arr[i];
        }
        int ans[]=new int[queries.length];

        for(int i=0;i<queries.length;i++)
        {
            if(queries[i][0]==0) ans[i]=pref[queries[i][1]];
            else
            {
                ans[i]=pref[queries[i][1]]^ pref[queries[i][0]-1];
            }
        }
        return ans;
        
    }
}