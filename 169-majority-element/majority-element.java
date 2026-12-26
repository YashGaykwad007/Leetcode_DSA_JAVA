import java.util.HashMap;
class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int max = nums.length/2;
        for(int i = 0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i],map.get(nums[i])+1);
            }
            else{
                map.put((nums[i]),1);
            }
            if(map.get(nums[i])>max){
                return nums[i];
            }
        }
        return -1;
    }
}