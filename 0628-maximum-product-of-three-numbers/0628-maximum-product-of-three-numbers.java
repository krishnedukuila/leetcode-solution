class Solution {
    public int maximumProduct(int[] nums) {

        Arrays.sort(nums);
        int n = nums.length;

        int max = 0;

        for(int i =0 ; i<n; i++){

            int product1 = nums[0] * nums[1] * nums[n-1];

            int product2 = nums[n-1] *  nums[n-2] * nums[n-3];

            max = Math.max( product1, product2);

        }

        return max;
        
    }
}