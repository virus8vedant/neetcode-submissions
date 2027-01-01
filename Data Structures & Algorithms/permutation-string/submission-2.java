class Solution {
    public boolean checkInclusion(String s1, String s2) {

        int counter = 0, len1 = s1.length(), len2 = s2.length(), start = 0, end = 0;

        int[] defaultFreq = new int[26];
        int[] frequencies = new int[26];

        for (int i = 0; i < len1; i++) {
            defaultFreq[(int) (s1.charAt(i) - 'a')]++;
        }

        frequencies = defaultFreq.clone();

        // for (int i = 0; i < len2; i++) {
        while (end < len2) {
            char curr = s2.charAt(end);
            
            if (frequencies[curr - 'a'] > 0) {
                counter++;
                frequencies[curr - 'a']--;
                end++;
            } else {
                counter = 0;
                start++;
                end = start;
                frequencies = defaultFreq.clone();
            }

            if (counter == len1) return true;
        }
        return false;
    }
}
