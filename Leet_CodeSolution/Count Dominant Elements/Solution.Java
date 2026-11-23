class Solution {
    public int countDominantElements(int[] nums) {
        int count=0;
        for(int i=0;i<nums.length;i++)
        {
            if(i==0)
            {
                if(i+1<nums.length)
                {
                    double a=nums[i+1]*(1.0);
                    if(nums[i]>=a)
                    {
                        count++;
                    }
                }
                else
                {
                    count++;
                }
            }
            else if(i==nums.length-1)
            {
                 double a=nums[i-1]*(1.0);
                 if(nums[i]>=a)
                    {
                        count++;
                    }
            }
            else
            {
                double a=(nums[i-1]+nums[i+1])*1.0;
                if(nums[i]>=a/2)
                {
                    count++;
                }
            }
        }

        return count;
    }
}
