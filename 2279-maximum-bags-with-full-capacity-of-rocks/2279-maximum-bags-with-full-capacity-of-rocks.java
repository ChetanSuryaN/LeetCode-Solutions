class Solution {
    public int maximumBags(int[] capacity, int[] rocks, int additionalRocks) 
    {
        for(int i=0;i<capacity.length;i++)
        {
            capacity[i]=capacity[i]-rocks[i];
        }        
        Arrays.sort(capacity);
        int i=0;
        while(capacity[i]==0) i++;

        while(additionalRocks>=capacity[i])
        {
            additionalRocks-=capacity[i];
            i++;
            if(i==capacity.length) return i;
        }
        return i;
    }
}