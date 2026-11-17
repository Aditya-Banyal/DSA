class Solution {
    public int minCostClimbingStairs(int[] cost) {
        int[] dp=new int[cost.length];
        Arrays.fill(dp,-1);
        return Math.min(fun(0,cost,dp),fun(1,cost,dp));
    }
    int fun(int id,int[] cost,int[] dp){
        if(id>=cost.length)return 0;
        if(dp[id]!=-1) return dp[id];
        int f=fun(id+1,cost,dp)+cost[id];
        int s=fun(id+2,cost,dp)+cost[id];
        dp[id]=Math.min(f,s);
        return dp[id];
    }

}