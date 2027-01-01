class MinStack 
{
    private int[] stack;
    private int top;
    private int[] minStack;
    private int minTop;
    private int min;
    public MinStack() 
    {
        stack=new int[5];
        top=-1;

        minStack=new int[stack.length];
        minTop=-1;
        min=Integer.MAX_VALUE;
    }
    
    public void push(int val) 
    {
        if(top==stack.length-1)
        {
            int[] newStack=new int[stack.length*2];
            for(int i=0;i<=top;i++)
            {
                newStack[i]=stack[i];
            }
            stack=newStack;
            int[] newMinStack=new int[minStack.length*2];
            for(int i=0;i<=minTop;i++)
            {
                newMinStack[i]=minStack[i];
            }
            minStack=newMinStack;
        }
        
        stack[++top]=val;
        int currmin=Integer.MAX_VALUE;
        if(minTop==-1)
        {
            currmin=val;
        }
        else 
        {
            currmin=Math.min(minStack[minTop],val);
        }
        minStack[++minTop] = currmin;
    }
    
    public void pop() 
    {
        if(top==-1)
        {
            System.out.println("Stack is empty.");
            return;
        }
        else
        {
            minTop--;
            top-=1;
        }
        
    }
    public int top() 
    {
        if(top==-1)
        {
            System.out.println("Stack is empty.");
            return -1;
        }
        return stack[top];
    }
    public int getMin() 
    {
        if(minTop==-1)
        {
            System.out.println("Stack is Empty.");
            return -1;
        }
        return minStack[minTop];
    }
}
