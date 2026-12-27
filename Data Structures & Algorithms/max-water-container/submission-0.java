class Solution 
{
    public int maxArea(int[] heights) 
    {
        int i=0;
        int j=heights.length-1;
        int max_Area=0;
        while(i<j)
        {
            int height=Math.min(heights[i],heights[j]);
            int area=height*(j-i);
            max_Area=Math.max(area,max_Area);
            if(heights[i]<heights[j])
            {
                i++;
            }
            else
            {
                j--;
            }
        }
        return max_Area;
    }
}
