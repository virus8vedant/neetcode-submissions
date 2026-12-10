class Solution {
    public int search(int[] nums, int target) {
        
        int start = 0, end = nums.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            // System.out.println("start: " + start + " :: end: " + end + " :: mid: " + mid);
            
            // eliminate outer values
            if (target < nums[start] && target > nums[end]) return -1;

            if (target == nums[mid]) return mid;

            // System.out.println("not found");


            // check which half is the sorted and then we check if element is present in that half
            if (nums[start] <= nums[mid]) {
                // first half is sorted
                if (target >= nums[start] && target < nums[mid]) end = mid - 1;
                else start = mid + 1;
            } else {
                if (target > nums[mid] && target <= nums[end]) start = mid + 1;
                else end = mid - 1;
            }
        }
        return -1;
    }
}
