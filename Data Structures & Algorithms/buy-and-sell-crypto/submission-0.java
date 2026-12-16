class Solution {
    public int maxProfit(int[] prices) {
        
        // maximise the difference
        int start = 0, curr = 1, res = 0;

        while (curr < prices.length) {
            res = Math.max(res, prices[curr] - prices[start]);
            if (prices[curr] < prices[start]) start = curr;
            curr++;
        }

        return res;
    }
}

// if curr < start: start = curr; curr++;
// 