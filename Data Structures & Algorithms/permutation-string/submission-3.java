class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int counter = 0, len1 = s1.length(), len2 = s2.length(), start = 0, end = 0;
        int[] frequencies = new int[26];

        for (int i = 0; i < len1; i++) {
            frequencies[(int) (s1.charAt(i) - 'a')]++;
        }

        while (start <= end && end < len2) {
            char curr = s2.charAt(end);

            // System.out.println("start: " + start + "; end: " + end + "; curr: " + curr + "; freqOfCurr: " + frequencies[curr - 'a'] + "\n counter: " + counter);
            
            if (frequencies[curr - 'a'] > 0) {
                counter++;
                frequencies[curr - 'a']--;
                end++;
            } else {
                // remove stats of the start element from the frq
                if (start != end) {
                    counter--;
                    frequencies[s2.charAt(start) - 'a']++;
                    // end++;
                } else end++;
                start++;
                // end = start;
            }

            if (counter == len1) return true;
        }
        return false;
    }
}
