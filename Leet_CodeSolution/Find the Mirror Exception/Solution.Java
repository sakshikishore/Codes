class Solution {
    public int findMirrorException(int[] nums) {
        HashSet<Integer> hset=new HashSet<Integer>();
        for(int i=0;i<nums.length;i++)
        {
            hset.add(nums[i]);
        }
        for(int i=0;i<nums.length;i++)
        {
            int val=nums[i];
            int rev=0;
            while(nums[i]>0)
            {
                int r=nums[i]%10;
                rev=rev*10+r;
                nums[i]=nums[i]/10;
            }
            if(!hset.contains(rev))
            {
                return val;
            }
        }

        return -1;
    }
}
