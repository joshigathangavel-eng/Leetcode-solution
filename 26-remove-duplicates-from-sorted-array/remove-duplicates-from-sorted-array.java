class Solution {
    public int removeDuplicates(int[] nums) {
        int n=nums.length;
        int j=0;
        for(int i=1;i<n;i++){
            if(nums[i]!=nums[i-1]){
                nums[j]=nums[i-1];
                j++;
            }
        }
        nums[j]=nums[n-1];
     
    return j+1;
    }
}