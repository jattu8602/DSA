/**
 * Problem Link : https://leetcode.com/problems/palindrome-number/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public boolean isPalindrome(int x) {
        if(x<0)return false;
        int real = x;
        int fake = 0;


        while(x>0){
            int temp = x%10;


        
            x = x/10;
            fake = fake *10 + temp;





        }
        return real ==fake;
        
    }
}
