class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int start = 1, end = 0;
        int res = Integer.MAX_VALUE;

        for (int i: piles) end = Math.max(end, i);

        while (start <= end) {
            int mid = start + (end - start) / 2;

            // System.out.println("start: " + start + " :: end: " + end + " :: mid: " + mid);

            // calc the val
            float time = calcTime(piles, mid);

            // System.out.println("time: " + time + " :: " + (int) time);

            if ((int)time > h) {
                start = mid + 1;
            } else {
                res = Math.min(res, mid);
                end = mid - 1;
            }
        }
        return res;
    }

    private float calcTime (int[] piles, int speed) {
        float time = 0;

        for (int i: piles) {
            time += i / speed + (i % speed > 0 ? 1 : 0);
        }

        return time;
    }
}
