class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int low=0;
         int high =0;

          int sum =0;
          int miny=Integer.MAX_VALUE;

          while(high< nums.length){

            sum+=nums[high];
            while(sum>=target){
                miny=Math.min(miny,high-low+1);
                sum-=nums[low];
                 low++;

            }
            high++;
          }
          return miny == Integer.MAX_VALUE ? 0 : miny;
        
    }
}