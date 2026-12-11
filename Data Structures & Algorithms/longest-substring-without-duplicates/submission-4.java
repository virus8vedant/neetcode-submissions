class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        if (s.length() == 0) return 0;

        int chars[] = new int[97]; // + 32 for printable characters
        char arr[] = s.toCharArray();

        // find the first duplicate - if found store the length of chars - reset the array - repeat

        int start = 0, end = 0, res = 1;

        while (end < s.length()) {
            int ele = chars[(int) arr[end] - 32 + 1];

            // System.out.println("start: " + arr[start] + " :: end: " + arr[end] + " :: ele: " + ele);

            if (ele != 0) {
                // duplicate found
                // System.out.println("duplicate ele found :: " + (ele - 1) + " :: s: " + start + ", " + end);
                res = Math.max(end - start, res);
                // System.out.println("res :: " + res);

                start = ele; // start from the first duplicte entry
                end = ele;
                chars = new int[96];
            } else {
                chars[(int) arr[end] - 32 + 1] = end + 1;
                end++;
            }
        }
        return Math.max(end - start, res);
    }
}
