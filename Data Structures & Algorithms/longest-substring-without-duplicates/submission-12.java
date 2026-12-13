class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        if (s.length() == 0) return 0;

        int start = 0, curr = 0, res = 1;
        // char[] arr = s.toCharArray();
        int [] counter = new int[97];

        while (curr < s.length()) {
            char c = s.charAt(curr);
            // System.out.println("item: " + c + " :: s: " + start + "; e: " + curr  + " :: res:"  + res);
            int i = (int) c - 32;

            // System.out.println("present?: " + counter[i]);

            if (counter[i] > 0 && start < counter[i]) {
                res = Math.max(res, curr - start);
                // duplicate found
                start = counter[i];
            } 
            // else {
            //     counter[i] = curr + 1;
            // }
            counter[i] = curr + 1;
            curr++;
        }
        // System.out.println("curr?: " + curr);
        // System.out.println("s: " + start + "; e: " + curr  + " :: res:"  + res);


        // if (start == 0) curr--;

        return Math.max(res, curr - start);
    }
}
