class Solution {
    public String sortVowels(String s) 
    {
        
        List<Character> vowel=new ArrayList<>();

        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(c=='A'||c=='E'||c=='I'||c=='O'||c=='U'||c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
            {
                
                vowel.add(c);
            }
        }
        Collections.sort(vowel);
        int j=-1;

        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(c=='A'||c=='E'||c=='I'||c=='O'||c=='U'||c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
            {
                sb.append(vowel.get(++j));
            }
            else
            {
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();        
    }
}