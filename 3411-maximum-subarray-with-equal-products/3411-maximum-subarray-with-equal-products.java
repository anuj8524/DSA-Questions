class Solution {
    public int maxLength(int[] nums) {
        int maxLen = 2;
        int left = 0;
        int currProd = 1;

        for (int right = 0; right < nums.length; right++) {
           while (gcd(currProd, nums[right]) > 1) {
                currProd /= nums[left];
                left++;
            }
            
            currProd *= nums[right];
            maxLen = Math.max(maxLen, right - left + 1);
        }

        return maxLen;
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}