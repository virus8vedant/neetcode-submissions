class Solution {
    public int search(int[] nums, int target) {
        
        int start = 0, end = nums.length - 1, t = target;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            // System.out.println("start: " + nums[start] + " :: end: " + nums[end] + " :: mid: " + nums[mid]);

            if (nums[mid] == target) return mid;

            // discard the search.
            if (nums[start] > target && nums[end] < target) return -1;

            // // consider the possibility of the number being in the first half
            // // else if (!(nums[mid] > target && nums[start] >= target) &&
            // //  (nums[mid] < target && nums[start] <= target))
            // else if (t >= nums[start] && (t < nums[mid]) || (t > nums[mid] && t > nums[end]))
            //     end = mid - 1;
            // else //if (nums[mid] < target && nums[end] >= target) {
            //     start = mid + 1;
            // // }
            // // else return -1;


            //finding the sorted half
            // first half
            if (nums[start] <= nums[mid]) {
                if (nums[start] <= target && target < nums[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                    // continue;
                }
            } else if (nums[mid] <= nums[end]) {
                if (nums[mid] < target && target <= nums[end]) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                    // continue;
                }
            } else {
                return -1;
            }

        }

        return -1;
    }
}
