class Solution {
    public int majorityElement(int[] nums) {
        int majorityelement=0;
        int count=0;
        for(int i=0;i<nums.length;i++){
            if(count==0){
                majorityelement=nums[i];
            }
            if(nums[i]==majorityelement){
                count++;
            }
            else{
                count--;
            }
        }
        return majorityelement;
    }
}