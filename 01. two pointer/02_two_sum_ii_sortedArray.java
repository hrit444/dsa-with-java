/*
Problem: leetcode (167) - Two Sum II - Input Array Is Sorted 

Input: numbers = [2,7,11,15], target = 9
Output: [1,2]
*/

class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int i = 0, j = numbers.length-1;
        while(i<j){
            if(numbers[i]+numbers[j] == target){
                return new int[]{++i, ++j};
            }else if(numbers[i]+numbers[j] > target){
                j--;
            }else{
                i++;
            }
        }
        return new int[]{};
    }
}