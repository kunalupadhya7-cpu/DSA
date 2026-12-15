class Solution {
    public int findKthLargest(int[] nums, int k) {
      Arrays.sort(nums);
      int ans=-1;
      int count =0;
      for(int i= nums.length-1;i>=0;i--){
        count++;
        ans=nums[i];
        if(count==k) break;
      
      }

 return ans;
        
    }
}