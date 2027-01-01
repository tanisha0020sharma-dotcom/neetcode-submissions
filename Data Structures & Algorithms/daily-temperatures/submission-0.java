class Solution 
{
    public int[] dailyTemperatures(int[] temperatures) 
    {
        int[] stack=new int[temperatures.length];
        int[] result=new int[temperatures.length];
        int top=-1;
      
        for(int i=0;i<temperatures.length;i++)
        {  
            while(top!=-1 && temperatures[i]>temperatures[stack[top]])
            {
                int poppedIndex=stack[top--];
                result[poppedIndex]=i-poppedIndex;
            }
            stack[++top]=i;
        }
        return result;
    }
}
