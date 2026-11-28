class Solution {
    public int jump(int[] nums) {
        int maxReach = 0;
        int minJumps = 0;
        int currentReach = 0;
        for(int i=0; i<nums.length - 1; i++){
            
            maxReach = Math.max(maxReach, i + nums[i]);

            if(i == currentReach){
                currentReach = maxReach;
                minJumps++;
            }
        }

        return minJumps;
    }
}
