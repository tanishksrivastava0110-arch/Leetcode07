class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int one=0,two=0;
        for(int i=cost.length-1;i>=0;i--){
            int sum=cost[i]+Math.min(one,two);
            two=one;
            one=sum;
        }
        return Math.min(one,two);
    }
}