package Java.s167;

class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int start = 0, end = numbers.length - 1;
        int[] idx = new int[2];
        while (start < end) {
            int sum = numbers[start] + numbers[end];
            if (target == sum) {
                idx[0] = start + 1;
                idx[1] = end + 1;
                break;
            } else if (target < sum) {
                end--;
            } else {
                start++;
            }
        }
        return idx;
    }
}
//Input: numbers = [2,7,11,15], target = 9
//Output: [1,2]
//Time:- O(n), Space:- O(1)
