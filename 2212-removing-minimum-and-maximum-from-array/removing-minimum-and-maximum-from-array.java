class Solution {
    public int minimumDeletions(int[] nums) {
        int n = nums.length;

        int max = nums[0];
        int maxIndex = 0;

        int min = nums[0];
        int minIndex = 0;

        for(int i=0; i<n; i++){
            if(nums[i] > max){
                max = nums[i];
                maxIndex = i;
            }
            if(nums[i] < min){
                min = nums[i];
                minIndex = i;
            }
        }
        int left = Math.max(maxIndex, minIndex) + 1;
        int right = n - Math.min(maxIndex, minIndex);
        int both = Math.min(maxIndex, minIndex) + 1 + n - Math.max(maxIndex, minIndex);

        return Math.min(left , Math.min(right, both));
    }
}