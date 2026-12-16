/**
 * Problem Link : https://leetcode.com/problems/majority-element/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        int candidate = -1 ; 
        int count = 0 ;
        for(int i = 0;i<n;i++){
            if(count ==0) candidate = nums[i];
            if(candidate == nums[i])count++;
            else count --;

        }
        return candidate;



    }
}
