class Solution {
    public int minOperations(int[] nums) 
    {
         HashMap<Integer,Integer> map=new HashMap<>(); 
        for(int num:nums)
        {
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int count=0;
        for(int num:map.keySet())
        {
            int c=map.get(num);
            if(c==1) return -1;

            count+=Math.ceil((double)c/3);

            

        }
        return count;
        
    }
}