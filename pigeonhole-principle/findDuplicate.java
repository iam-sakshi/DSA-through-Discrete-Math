/*
Given an array of integers nums containing n + 1 integers where each integer is in the range [1, n] inclusive.
There is only one repeated number in nums, return this repeated number.
You must solve the problem without modifying the array nums and using only constant extra space.

*/

class Solution {
    public int findDuplicate(int[] nums) {
        boolean[] validate= new boolean[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            if(validate[nums[i]]==false)
            validate[nums[i]]=true;
            else
            return nums[i];
        }
        return -1;
    }
}
