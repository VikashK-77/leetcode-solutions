class Solution {
    public int[] sortArrayByParityII(int[] nums) {

        int evenIndex = 0;
        int oddIndex = 1;

        while (evenIndex < nums.length &&
               oddIndex < nums.length) {

            if (nums[evenIndex] % 2 == 0) {
                evenIndex += 2;
            }
            else if (nums[oddIndex] % 2 != 0) {
                oddIndex += 2;
            }
            else {
                int temp = nums[evenIndex];
                nums[evenIndex] = nums[oddIndex];
                nums[oddIndex] = temp;

                evenIndex += 2;
                oddIndex += 2;
            }
        }

        return nums;
    }
}