class Solution {
    public List<List<Integer>> findWinners(int[][] matches) 
    {       
        int freq[]=new int[100001];
        for(int i=0;i<matches.length;i++)
        {
            freq[matches[i][0]]++;
            freq[matches[i][1]]++;
        }
        HashMap<Integer,Integer> map=new HashMap<>();    
        for(int i=0;i<matches.length;i++)
        {
            map.put(matches[i][1],map.getOrDefault(matches[i][1],0)+1);
        }
        List<List<Integer>> list=new ArrayList<>();
        List<Integer> zero=new ArrayList<>();
        List<Integer> one=new ArrayList<>();
        for(int i=0;i<100001;i++)
        {
            if(freq[i]>0)
            {
                if(map.getOrDefault(i,-2)==1)
                {
                    one.add(i);
                }
                if(map.getOrDefault(i,-2)==-2)
                {
                    zero.add(i);
                }
            }
        }
        list.add(zero);
        list.add(one);
        return list;
        
    }
}