class Solution {
    public int maxConsecutive(int bottom, int top, int[] special) 
    {
        if(top-bottom==special.length-1) return 0;
        Arrays.sort(special);
        int max=Integer.MIN_VALUE;
        max=Math.max(max,top-special[special.length-1]);
        max=Math.max(max,special[0]-bottom);
        
        for(int i=1;i<special.length;i++)
        {
            max=Math.max(special[i]-special[i-1]-1,max);
        }
        return max;        
    }
}