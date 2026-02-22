class Solution {
    public int[] searchRange(int[] nums, int target) {
        int f = -1;
        int l = -1;
        for (int i = 0; i < nums.length; i++) {
            if (target == nums[i]) {
                f = i;
                break;
            }
        }
        for (int i = nums.length - 1; i >= 0; i--) {
            if (target == nums[i]) {
                l = i;
                break;
            }
        }
        return new int[]{f, l};
    }
}