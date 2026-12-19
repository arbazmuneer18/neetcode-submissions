class Solution {
    public int maxArea(int[] heights) {
        int s = 0;
        int e = heights.length -1;
        int maxArea = 0;
        while(s<e){
            int area = Math.min(heights[s], heights[e])*(e-s);
            maxArea = Math.max(area, maxArea);

            if(heights[s]<heights[e]){
                s++;
            }else{
                e--;
            }
        }
        return maxArea;
    }
}
