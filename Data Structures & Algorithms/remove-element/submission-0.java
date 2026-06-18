class Solution {
    public int removeElement(int[] nums, int val) {
        if(nums.length==0)
        {
            return 0;
        }
        int n=nums.length;
        int temp[]=new int[n];
        int j=0;
        for(int i=0;i<n;i++)
        {
            if(nums[i]!=val)
            {
                temp[j++]=nums[i];
                
            }
        }
        for(int i=0;i<n;i++)
        {
            nums[i]=temp[i];
        }
        return j;
    }
}