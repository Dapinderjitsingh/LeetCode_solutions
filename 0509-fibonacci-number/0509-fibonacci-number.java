// class Solution {
//     public int fib(int n) {
//         if(n<=1) return n;
//         return fib(n-1)+fib(n-2);
//     }
// }
// class Solution{
//     public int fib(int n){
//         if(n<=1) return n;
//         int prev2=0;
//         int prev1=1;  
//         int curr=0;
//         for(int i=2;i<=n;i++){
//             curr=prev1+prev2;
//             prev2=prev1;
//             prev1=curr;

//         }
//         return curr;
//     }
// }



class Solution{
    public int fib(int n){
        int[] dp = new int[n + 1];
        Arrays.fill(dp, -1);
        return solve(n , dp); 
    }
    private int solve(int n , int[] dp){
        if(n <= 1)return n;
        if(dp[n] != -1){
            return dp[n];
        }
        return dp[n] = solve(n - 1, dp) + solve(n - 2, dp);
    }
}