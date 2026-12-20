class Solution {
    public void moveZeroes(int[] nums) {
        int i=0,n=nums.length-1;
        for(int j=0;j<=n;j++){
            if(nums[j]!=0){
                nums[i]=nums[j];
                i++;
            }
        }
        for(int j=i;j<=n;j++){
            nums[j]=0;
        }

    }
}