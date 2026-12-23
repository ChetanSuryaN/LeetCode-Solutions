class Solution {
    public long smallestNumber(long num) 
    {
        if(num<0)
        {
            num=-num;
           char[] digits = Long.toString(num).toCharArray();
           Arrays.sort(digits);

           String desc = new StringBuilder(new String(digits)).reverse().toString();
           long result = Long.parseLong(desc); 
            return -result;
        }
        if(num==0) return 0;
        
        char[] digits = Long.toString(num).toCharArray();
           Arrays.sort(digits);

        int i=0;
        while(digits[i]=='0')
        {
            i++;
        }
        char c=digits[0];
        digits[0]=digits[i];
        digits[i]=c;

        String desc = new StringBuilder(new String(digits)).toString();
           long result = Long.parseLong(desc); 
           return result;




        
    }
}