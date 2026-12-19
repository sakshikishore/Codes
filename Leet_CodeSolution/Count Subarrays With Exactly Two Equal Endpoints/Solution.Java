class Solution {
    public int countSubarrays(int[] nums) {
        int count=0;
        HashSet<Integer> hset=new HashSet<Integer>();
        for(int i=0;i<nums.length;i++)
        {
            if(!hset.contains(nums[i]))
            {
                hset.add(nums[i]);
            }
            else
            {
                count++;
            }
        }

        return count;
    }
}
