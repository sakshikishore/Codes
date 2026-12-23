class Solution {
    public long extremumRatioSum(int[] nums) {
        long ans=nums.length;
        long count=0;
        for(int i=1;i<nums.length;i++){
            if(nums[i]==nums[i-1])
            {
                count++;
            }
            else
            {
               ans+=((count*(count+1))/2);
               count=0;
            }
        }

         ans+=((count*(count+1))/2);

        return ans;

    }
}
