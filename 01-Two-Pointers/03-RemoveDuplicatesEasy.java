// Problem: Remove Duplicates (easy)
// Pattern: Two Pointers
// Add your solution below.

class RemoveDuplicatesEasy {
    class Solution {
    public int removeDuplicates(int[] nums) {
        int i=0; // this to alloted
        int j = 1;//check
        int uni = 1;//how many unique element hai 
        while(j<nums.length){
            if(nums[i]==nums[j]){
                j++;
                continue;
            }
            else{
                nums[i+1] = nums[j];
                i++;
                uni++;
                j++;
            }
        }
    return uni;
        
    }
}
}
