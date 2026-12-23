class Solution {
    public String removeOccurrences(String s, String part) 
    {
        while(s.contains(part))
        {
            int start=s.indexOf(part);
            int end=start+part.length();
            StringBuilder sb=new StringBuilder(s.substring(0,start));
            sb.append(s.substring(end,s.length()));
            s=sb.toString();
        }
        return s;
        
    }
}