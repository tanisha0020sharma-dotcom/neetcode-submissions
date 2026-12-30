class Solution 
{
    public int[] maxSlidingWindow(int[] nums, int k) 
    {
        int n=nums.length;
        int index=0;
        int[] ans=new int[n-k+1];
        Deque<Integer> de=new ArrayDeque<>();
        for(int j=0;j<n;j++)
        {
            while(!de.isEmpty() && de.peekFirst()<=j-k)
            {
                de.pollFirst();
            }
            while(!de.isEmpty() && nums[de.peekLast()]<=nums[j])
            {
                de.pollLast();
            }
            de.offerLast(j);
            if(j>=k-1)
            {
                ans[index++]=nums[de.peekFirst()];
            }
        }
        return ans;
    }
}
