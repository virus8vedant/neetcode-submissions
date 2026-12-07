class Solution {
    public int largestRectangleArea(int[] heights) {
        
        int len = heights.length;
        Stack<Integer> stack = new Stack<>();
        int max = 0;

        for (int i = 0; i < len; i++) {
            
            while (!stack.isEmpty()) {
                // remove elements from stack if currenbt element is lesser
                int peek = stack.peek();

                if (heights[i] < heights[peek]) {
                    // mark and calc
                    int end = i - 1;
                    int ele = stack.pop();
                    int start;
                    
                    if (!stack.isEmpty()) {
                        start = stack.peek() + 1;
                    } else start = 0;

                    // calc
                    max = Math.max(max, (end - start + 1) * heights[ele]);
                } else break;
            }

            stack.add(i);
        }

        while (!stack.isEmpty()) {
            int ele = stack.pop(), start;

            if (!stack.isEmpty()) {
                start = stack.peek() + 1;
            } else start = 0;

            max = Math.max(max, (len - 1 - start + 1) * heights[ele]);
            
        }

        return max;
    }
}
