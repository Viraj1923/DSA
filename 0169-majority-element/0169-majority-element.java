class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int limit=nums.length/2;
        for(int i:nums){
            map.put(i,map.getOrDefault(i,0)+1);
        }

        for(int i=0;i<nums.length;i++){
            if(map.get(nums[i])>limit){
                return nums[i];
            }
        }
        return -1;
    }
}