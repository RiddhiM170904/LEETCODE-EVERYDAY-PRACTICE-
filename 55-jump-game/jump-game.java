class Solution {
    public boolean canJump(int[] nums) {
        int max = 0;
        int n = nums.length;
        if(n==1) return true;
        if(nums[0]==0) return false;
        for(int i=0;i<nums.length;i++){
            if(i>max) return false;
            if(max>=n-1){
                return true;
            }
            max = Math.max(max,nums[i]+i);
        }
        return false;
    }
}