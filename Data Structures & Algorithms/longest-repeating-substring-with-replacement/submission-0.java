class Solution 
{
    public int characterReplacement(String s, int k) 
    {
        int i=0;
        int ans=0;
        int maxFreq=0;
        int[] freq=new int[26];
        for(int j=0;j<s.length();j++)
        {
            freq[s.charAt(j)-'A']+=1;
            maxFreq=Math.max(maxFreq,freq[s.charAt(j)-'A']);
            while((j-i+1)-maxFreq>k)
            {
                freq[s.charAt(i)-'A']-=1;
                i++;
            }
            ans=Math.max(ans,j-i+1);
        }
        return ans;
        
    }
}
