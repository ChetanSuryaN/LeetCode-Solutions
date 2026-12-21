class Solution {
    public List<List<Integer>> findMatrix(int[] nums) 
    {
        List<Integer> list=new ArrayList<>();
        for(int num:nums) list.add(num);
        List<List<Integer>> ans=new ArrayList<>();
        while(true)
        {
            List<Integer> temp=new ArrayList<>();
            int i=0;
             while(i<list.size())
             {
                if(!temp.contains(list.get(i)))
                {
                    temp.add(list.get(i));
                    list.remove(list.get(i)); 
                    i--;
                }
                i++;
             }

             ans.add(temp);
             if(list.size()==0) return ans;
        }
        
    }
}