class Solution {
    public int wateringPlants(int[] plants, int capacity) 
    {
        int steps=0;
        int start=capacity;
        for(int i=0;i<plants.length;i++)
        {
            if(capacity<plants[i])
            { 
                steps+=(2*i);
                capacity=start;
                
            }

           
                capacity-=plants[i];
            
        }
        return steps+plants.length;        
    }
}