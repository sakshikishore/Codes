class Solution {
    public int countConsistent(int[] nums) {
        int count=0;
        for(int i=0;i<nums.length;i++)
        {
            int min=nums[i];
            int bitAnd=nums[i];
            count++;
            for(int j=i+1;j<nums.length;j++)
            {
                if(nums[j]<min)
                {
                    min=nums[j];
                }
                bitAnd=(bitAnd & nums[j]);
                if(bitAnd==min)
                {
                    count++;
                }
            }
        }

        return count;
    }
}
