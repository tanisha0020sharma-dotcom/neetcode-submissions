class Solution 
{
    public boolean checkInclusion(String s1, String s2) 
    {
        int n=s1.length();
        if(n>s2.length())
        {
            return false;
        }
        int[] freq=new int[26];
        for(int i=0;i<n;i++)
        {
            freq[s1.charAt(i)-'a']+=1;
            freq[s2.charAt(i)-'a']-=1;
        }
        if(isMatch(freq))
        {
            return true;
        }
        for(int j=n;j<s2.length();j++)
        {
           freq[s2.charAt(j-n)-'a']++;
           freq[s2.charAt(j)-'a']-=1;
           if(isMatch(freq))
           {
                return true;
           }
        }
        return false;
    }
    public boolean isMatch(int[] freq)
    {
        for(int i=0;i<26;i++)
        {
            if(freq[i]!=0)
            {
                return false;
            }
        }
        return true;
    }
}
