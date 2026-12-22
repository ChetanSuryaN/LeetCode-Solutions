class Solution {
    public int[] pivotArray(int[] nums, int pivot) 
    {
        ArrayList<Integer> before=new ArrayList<>(); 
        ArrayList<Integer> after=new ArrayList<>(); 
        int freq=0;
        for(int num:nums)
        {
            if(num<pivot)
            {
                before.add(num);
            }
            else if(num>pivot)
            {
                after.add(num);
            }
            else
            {
                freq++;
            }
        } 
        int j=0;
        for(int i=0;i<before.size();i++)
        {
            nums[j]=before.get(i);
            j++;
        }    
        for(int i=0;i<freq;i++)
        {
            nums[j]=pivot;
             j++;
        }    
        for(int i=0;i<after.size();i++)
        {
            nums[j]=after.get(i);
             j++;
        }    
        return nums;
    }
}