class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        if (nums1.length == 0 || nums2.length == 0) {
            int[] arr = nums1.length == 0 ? nums2 : nums1;
            int half = arr.length / 2;
            if (arr.length % 2 == 0) {
                return (arr[half] + arr[half - 1] + 0.0) / 2;
            } else {
                return arr[half];
            }
        }

        int n1 = nums1.length, n2 = nums2.length;
        if (n1 > n2) return findMedianSortedArrays(nums2, nums1);

        int ml = (n1 + n2) / 2;
        int isEven = (n1 + n2) % 2;

        int low = 0, high = n1;

        while (low <= high) {
            int tA = low + (high - low) / 2;
            int tB = ml - tA;

            // System.out.println("tA: " + tA + " :: tB: " + tB);

            int leftA = tA == 0 ? Integer.MIN_VALUE : nums1[tA - 1];
            int rightA = tA == n1 ? Integer.MAX_VALUE : nums1[tA];
            int leftB = tB == 0 ? Integer.MIN_VALUE : nums2[tB - 1];
            int rightB = tB == n2 ? Integer.MAX_VALUE : nums2[tB];

            // System.out.println("lA: " + leftA + " :: leftB: " + leftB + "; rA: " + rightA + " :: rB: " + rightB);

            if (rightA < leftB) {
                // System.out.println("si senor");
                low = tA + 1; 
            }
            else if (leftA > rightB) {
                high = tA - 1;
            } else {
                int minRight = Math.min(rightA, rightB);

                if (isEven % 2 == 0) {
                    return (0.0 + minRight + Math.max(leftA, leftB)) / 2;
                }
                return minRight;
            }
        }
        return 0;
    }
}
