class Solution {
    public int characterReplacement(String s, int k) {
        // 65 - 90 -- 26
        int[] counts = new int[26];
        int start = 0, end = 0, maxFreqIndex = 0, res = 0;

        while (start <= end && end < s.length()) {

            
            int curr = s.charAt(end) - 'A';
            int window = end - start + 1;
            counts[curr]++;

            // if (counts[curr] > counts[maxFreqIndex]) maxFreqIndex = curr;
            maxFreqIndex = getMaxFreq(counts);

            int calc = window - counts[maxFreqIndex];

            // System.out.println(":- start: " + start + "; end: " + end + "; wind: " + window + "; calc: " + calc + "  -:");

            if (calc <= k) res = Math.max(res, window);
            else {
                // more than permitted replacements required
                counts[s.charAt(start) - 'A']--;
                /*if (calc > k)*/ start++;
            }

            // System.out.println("in the end: " + res);
            end++;
        }
        return res;
    }

    private int getMaxFreq(int[]arr) {
        int resIndex = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[resIndex] < arr[i]) resIndex = i;
        }
        return resIndex;
    }
}


/*

left = 0
right = 1
currentDistinctEnd = 1
currentChar = [0]
kCounter = k;

while (left <= right && right < n)
    res = Math.max(res, right - left)
    if [right] == currentChar:
        continue;
    if kCounter == k: currentDistinctEnd = right;
    if (kCounter == 0)
        left = currentDistinctEnd
        kCounter = k;
        currentChar = [right]
    else:
        kCounter--;

    right++;


*/