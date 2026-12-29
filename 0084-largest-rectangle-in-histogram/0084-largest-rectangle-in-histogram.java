class Solution {
    public int largestRectangleArea(int[] heights) {

        Stack<Integer> st = new Stack<>();
        int max = 0;

        for(int i = 0; i <= heights.length; i++) {

            int curr = (i == heights.length) ? 0 : heights[i];

            while(!st.isEmpty() && heights[st.peek()] > curr) {

                int index = st.pop();

                int height = heights[index];

                int right = i;

                int left = st.isEmpty() ? -1 : st.peek();

                int width = right - left - 1;

                int area = height * width;

                max = Math.max(max, area);
            }

            st.push(i);
        }

        return max;
    }
}