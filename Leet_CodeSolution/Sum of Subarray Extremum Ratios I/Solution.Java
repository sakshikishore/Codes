class Solution {
    public double extremumRatioSum(int[] nums) {
        double ans=0;
        for(int i=0;i<nums.length;i++)
        {
            double max=nums[i]*(1.0),min=nums[i]*(1.0);
             ans+=(max/min);
            for(int j=i+1;j<nums.length;j++)
            {
                if(nums[j]>max)
                {
                    max=nums[j];
                }
                else if(nums[j]<min)
                {
                    min=nums[j];
                }
                 max=max*1.0;
                 min=min*1.0;
                 ans+=(max/min);
            }

        }

        return ans;
    }
}
