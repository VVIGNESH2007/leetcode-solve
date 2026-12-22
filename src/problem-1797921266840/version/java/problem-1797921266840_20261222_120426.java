// Last updated: 22/12/2026, 12:04:26
1class Solution {
2    public int missingNumber(int[] nums) {
3        int n=nums.length;
4        int ans=n+((n*(n-1))/2);
5        int sum=0;
6        for(int i=0;i<n;i++){
7            sum+=nums[i];
8        }
9        return ans-sum;
10    }
11}