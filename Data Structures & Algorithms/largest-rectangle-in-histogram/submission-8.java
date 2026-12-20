class Solution {
    public int largestRectangleArea(int[] heights) {

        Stack<Integer> stack = new Stack<>();
        int len = heights.length, res = 0;

        for (int i = 0; i < len; i++) {
            // finding end point
            while (!stack.isEmpty()) {
                int peek = stack.peek();
                if (heights[peek] > heights[i]) {
                    // mark the end point for the element at peek
                    int end = i;
                    stack.pop();
                    int start = stack.isEmpty() ? 0 : stack.peek() + 1;

                    // calc area
                    res = Math.max(res, (end - start) * heights[peek]);
                } else break;
            }
            stack.add(i);
        }

        while (!stack.isEmpty()) {
            int peek = stack.pop();
            int start = stack.isEmpty() ? 0 : stack.peek() + 1;

            // calc area
            res = Math.max(res, (len - start) * heights[peek]);
        }

        return res;
    }
}
