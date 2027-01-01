class Solution 
{
    public int evalRPN(String[] tokens) 
    {
        String[] stack=new String[tokens.length];
        int top=-1;
        for(String s:tokens)
        {
            if(s.equals("+"))
            {
                int a=Integer.parseInt(stack[top]);
                top--;
                int b=Integer.parseInt(stack[top]);
                top--;
                stack[++top]=""+(b+a);
            }
            else if(s.equals("*"))
            {
                int a=Integer.parseInt(stack[top]);
                top--;
                int b=Integer.parseInt(stack[top]);
                top--;
                stack[++top]=""+(b*a);
            }
            else if(s.equals("/"))
            {
                int a=Integer.parseInt(stack[top]);
                top--;
                int b=Integer.parseInt(stack[top]);
                top--;
                stack[++top]=""+(b/a);
            }
            else if(s.equals("-"))
            {
                int a=Integer.parseInt(stack[top]);
                top--;
                int b=Integer.parseInt(stack[top]);
                top--;
                stack[++top]=""+(b-a);
            }
            else
            {
                stack[++top]=s;
            }
        }
        return Integer.parseInt(stack[top]);
    }
}
