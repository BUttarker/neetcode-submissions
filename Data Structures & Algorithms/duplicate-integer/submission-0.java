//double for loop. one time get the num, then check rest of the values and return true if num is the same as any other number.
class Solution {
    public boolean hasDuplicate(int[] nums) {

        for(int i = 0; i < (nums.length); i++) { 
            for(int j = (i + 1); j < (nums.length); j++) {
                if(nums[i] == nums[j]) {
                    return true;
                }
            }
        }
        return false;
    }
}