class Solution {
    public long findTheArrayConcVal(int[] nums) {
        long concatenation=0;

        int l=0;
        int r=nums.length-1;
        while(l<r){
            int digits = String.valueOf(nums[r]).length();
            concatenation+=nums[l]*Math.pow(10,digits)+ nums[r];
        
            l++;
            r--;
        }

        if(nums.length%2==1){
            concatenation+=nums[nums.length/2];
        }

        return concatenation;
    }
}