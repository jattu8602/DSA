/**
 * Problem Link : https://leetcode.com/problems/count-subarrays-of-length-three-with-a-condition/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int countSubarrays(int[] nums) {
        int n = nums.length;
        int count = 0 ; 
        for(int i = 0 ; i<n-2;i++){
            if(2*(nums[i]+nums[i+2])==nums[i+1]){
                count ++;
            }
        }

return count;
    }
}
