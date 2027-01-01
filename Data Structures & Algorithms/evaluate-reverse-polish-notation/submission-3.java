class Solution 
{
    public int evalRPN(String[] tokens) 
    {
        int[] stack=new int[tokens.length];
        int top=-1;
        for(String s:tokens)
        {
            if(s.equals("+") || s.equals("*") || s.equals("/") || s.equals("-"))
            {
                int a=stack[top--];
                int b=stack[top--];
                int result=0;
            
                switch (s)
                {
                    case "+":
                        result=b+a;
                        break;
                    case "-":
                        result=b-a;
                        break;
                    case "*":
                        result=b*a;
                        break;
                    case "/":
                        result=b/a;
                        break;
                }
                stack[++top]=result;
            }
            else
            {
                stack[++top]=Integer.parseInt(s);
            }
        }
        return stack[top];
    }
    
}
