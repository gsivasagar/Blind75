package Java.s704;

class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int start = 0, end = nums.length - 1;
        while (start <= end) {
            int mid = (end + start) / 2;
            // System.out.println("mid: " + mid + " val: " + nums[mid]);
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                // System.out.println("mid is smaller: " + nums[mid]);
                start = mid + 1;
            } else if (nums[mid] > target) {
                // System.out.println("mid is greater: " + nums[mid]);
                end = mid - 1;
            }
        }
        return -1;
    }
}
//Input: nums = [-1,0,3,5,9,12], target = 9
//Output: 4
//Time:- O(logn), Space:- O(1)
