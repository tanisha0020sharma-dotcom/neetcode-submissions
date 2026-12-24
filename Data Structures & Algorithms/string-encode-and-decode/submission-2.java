class Solution {

    public String encode(List<String> strs) 
    {
        StringBuilder en=new StringBuilder();
        for(int i=0;i<strs.size();i++)
        {
            en.append(strs.get(i).length()).append("#").append(strs.get(i));
        }
        return en.toString();
    }

    public List<String> decode(String str) 
    {
        List<String> list=new ArrayList<>();
        int i=0;
        while(i<str.length())
        {
            int j=i;
            while(str.charAt(j)!='#')
            {
                j+=1;
            }
            int len=Integer.parseInt(str.substring(i,j));
            i=j+1;
            list.add(str.substring(i,len+i));
            i=i+len;
        }
        return list;

    }
}
