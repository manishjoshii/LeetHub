class Solution {
    public int majorityElement(int[] nums) {
        int count = 0, curr = nums[0];

        for (int n : nums) {
            if (curr == n || count <= 0) {
                count++;
                curr = n;
            } else {
                count--;
            }
        }
        return curr;
    }
}