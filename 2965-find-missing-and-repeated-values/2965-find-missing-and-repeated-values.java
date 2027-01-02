class Solution {
    public int[] findMissingAndRepeatedValues(int[][] grid) {
        int n = grid.length * grid.length;
        Set<Integer> set = new HashSet<Integer>();
        int repeatedNumber = 0, missingNumber = 0;
        int expectedSum = (n * (n + 1)) / 2;
        int sum = 0;

        for (int[] nums : grid) {
            for (int m : nums) {
                sum += m;
                if (set.contains(m)) {
                    repeatedNumber = m;
                }
                set.add(m);
            }
        }

        missingNumber = expectedSum + repeatedNumber - sum;

        return new int[] { repeatedNumber, missingNumber };
    }
}