class Solution {
    public int findNumbers(int[] nums) {
        int count =0;
        int digits=0;
        for(int i =0;i<nums.length;i++){
            while(nums[i]>0){
                int a =nums[i]/10;
                nums[i]=a;
                digits++;

            }
            if(digits%2==0){
                count++;
            }
            digits=0;
        }
    return count;

        
    }
}