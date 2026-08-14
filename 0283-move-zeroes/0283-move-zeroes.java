class Solution {
    public void moveZeroes(int[] nums) {
        int left = -1;
        int n = nums.length;
        for(int i=0; i<n; i++)
        { 
            if(nums[i]==0)
            {
                left = i;
                break;
            }
        }
        if(left==-1) return;
        for(int i = left+1; i<n; i++)
        {
            if(nums[i]!=0)
            {
                int temp = nums[i];
                nums[i] = nums[left];
                nums[left]=temp;
                left++;
            }
        }

    }
}