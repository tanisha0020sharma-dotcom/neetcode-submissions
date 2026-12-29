class Solution 
{
    public String minWindow(String s, String t) 
    {
        int n=t.length();
        if(n>s.length()) return "";
        HashMap<Character,Integer> t_map=new HashMap<>();
        HashMap<Character,Integer> s_map=new HashMap<>();
        for(int i=0;i<n;i++)
        {
            char ch=t.charAt(i);
            t_map.put(ch,t_map.getOrDefault(ch,0)+1);
        }
        int i=0;
        int min=Integer.MAX_VALUE;
        int start=0;
        int formed=0;
        int required=t_map.size();
        for(int j=0;j<s.length();j++)
        {
            char ch=s.charAt(j);
            s_map.put(ch,s_map.getOrDefault(ch,0)+1);
            if(t_map.containsKey(ch) && t_map.get(ch).intValue()==s_map.get(ch).intValue())
            {
                formed+=1;
            }
            //jb tk window valid hai
            while(formed==required)
            {
                if(j-i+1 < min)
                {
                    min=j-i+1;
                    start=i;
                }
                char left=s.charAt(i);
                s_map.put(left,s_map.get(left)-1);
                if(t_map.containsKey(left) && s_map.get(left).intValue()<t_map.get(left).intValue())
                {
                    formed-=1;
                }
                i+=1;
            }
        }
        return min==Integer.MAX_VALUE?"":s.substring(start,start+min);
    }
}
