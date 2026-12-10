class Solution {
    public int numIdenticalPairs(int[] nums) {
        int count=0;
        int l=0;
        int r=l+1;
        for(int i=0;i<nums.length* (nums.length - 1) / 2;i++){
            if(nums[l]==nums[r]){
                count++;
            }
            r++;
            if(r==nums.length){
                l++;
                r=l+1;
            }
        }
        return count;
    }
}