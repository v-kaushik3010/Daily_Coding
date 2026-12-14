// Last updated: 12/14/2026, 5:18:37 PM
class Solution {
    public int minMoves2(int[] nums) {
        
        int n = nums.length;
        int ans = 0;
        int av = 0;

        Arrays.sort(nums);

        if(n %2 != 0){
            av = nums[((n+1)/2)-1];
        }
        else{
            av = (nums[n/2 -1] + nums[(n+1)/2 -1])/2;
        }

        for(int i: nums){
            ans+= Math.abs(av-i);
        }

        return ans;

    }
}