class Solution {
    public int findNumbers(int[] nums) {
        int count =0;
        
        for(int i =0;i<nums.length;i++){
            int c=nums[i];
            int digits=0;
            while(c>0){
                int a =c/10;
                c=a;
                digits++;

            }
            if(digits%2==0){
                count++;
            }
            
        }
    return count;

        
    }
}