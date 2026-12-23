class Solution {
    public int minimumDistance(int[] nums) 
    {
        HashMap<Integer,List<Integer>> map=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            List<Integer> list=map.getOrDefault(nums[i],new ArrayList<>());
            list.add(i);
            map.put(nums[i],list);
        }
        int ans=Integer.MAX_VALUE;
        for(int num:map.keySet())
        {
            List<Integer> list=map.get(num);
            for(int i=1;i<list.size()-1;i++)
            {
                int dis=Math.abs(list.get(i)-list.get(i-1))+Math.abs(list.get(i)-list.get(i+1))+Math.abs(list.get(i+1)-list.get(i-1));
                ans=Math.min(ans,dis);
            }
        }
        return ans==Integer.MAX_VALUE?-1:ans;

        
    }
}