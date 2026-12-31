class Solution {
    public int[] productExceptSelf(int[] nums) {
        int acc = 1;
        int[] res = new int[nums.length];
        for(int i = 0; i < nums.length; i++){
            res[i] = acc;
            acc = nums[i] * acc;
        }
        acc = 1;
        for(int i = nums.length - 1; i >= 0; i--){
            res[i] = res[i] * acc;
            acc = nums[i] * acc;
        }
        return res;
    }
}  
