class Solution {
    public int secondHighest(String s) 
    {
        int max1=-1;
        int max2=-1;
        for(int i=0;i<s.length();i++)
        {
            if(Character.isDigit(s.charAt(i)))
            {
                int val=s.charAt(i)-'0';
                if(val>max1) 
                { 
                    max2=max1;
                    max1=val;
                }
                else if(val>max2&&val!=max1)
                {
                    max2=val;
                }
            }
        }
        return max2;
        
    }
}