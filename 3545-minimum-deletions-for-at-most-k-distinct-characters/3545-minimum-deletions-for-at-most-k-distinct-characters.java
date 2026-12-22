class Solution {
    public int minDeletion(String s, int k) 
    {
        int freq[]=new int[26];
        for(char c:s.toCharArray())
        {
            freq[c-'a']++;
        }
        Arrays.sort(freq);
        int sum=0;
        for(int i=25-k;i>=0;i--)
        {
            sum+=freq[i];
        }    
        return sum;   
    }
}