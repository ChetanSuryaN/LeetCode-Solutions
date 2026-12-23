class Solution {
    public List<Integer> findLonely(int[] nums) 
    {
        int freq[]=new int[1000001];
        for(int num:nums)
        {
            freq[num]++;
        }
        List<Integer> list=new ArrayList<>();
        if(freq[0]==1&&freq[1]==0) list.add(0);

        for(int i=1;i<1000000;i++)
        {
            if(freq[i]==1&&freq[i-1]==0&&freq[i+1]==0)
            {
                list.add(i);
            }
        }
        if(freq[1000000]==1&&freq[999999]==0)
        {
            list.add(1000000);
        }
        return list;
        
    }
}