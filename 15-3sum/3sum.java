class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
    int n = nums.length;
     int temp = 0;
     for(int i = 0;i<nums.length;i++){
        for(int j=i+1;j<nums.length;j++){
            if(nums[i]>nums[j]){
                temp=nums[i];
                nums[i]=nums[j];
                nums[j]=temp;
            }
        }
     }
     for(int i =0;i<nums.length;i++){
        System.err.println(nums[i]+" ");
     }
     List<List<Integer>>ans = new ArrayList<>();
     for(int i=0;i<n-2;i++){
          if(i>0&&nums[i]==nums[i-1])
        continue;
        int left = i+1;
        int right = n-1;
        int s = -1*nums[i];
        while(left<right){
            int sum = nums[left]+nums[right];
            if(sum==s){
                List<Integer> stored = new ArrayList<>();
                stored.add(nums[i]);
                stored.add(nums[left]);
                stored.add(nums[right]);
                ans.add(stored);
                left++;
                right--;
                while(left<n&&nums[left]==nums[left-1]){
                    left++;
                }
                while(right>=0 && nums[right]==nums[right+1]){
                    right--;
                }
            }
            else if (sum<s){
                left++;
            }
            else{
                right--;
            }
        }
     }
     return ans ;
    }
}