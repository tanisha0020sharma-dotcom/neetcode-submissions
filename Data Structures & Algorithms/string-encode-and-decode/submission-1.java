class Solution {

    public String encode(List<String> strs) 
    {
        StringBuilder en=new StringBuilder();
        for(int i=0;i<strs.size();i++)
        {
            en.append(strs.get(i)).append("₹");
        }
        return en.toString();
    }

    public List<String> decode(String str) 
    {
        StringBuilder de=new StringBuilder();
        List<String> list=new ArrayList<>();
        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i)!='₹')
            {
                de.append(str.charAt(i));
            }
            else
            {
                list.add(de.toString());
                de.setLength(0);
            }
            
        }
        return list;

    }
}
