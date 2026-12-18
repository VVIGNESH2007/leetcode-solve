// Last updated: 18/12/2026, 09:49:25
1class Solution {
2    public int findPeakElement(int[] nums) {
3        int n=nums.length;
4        if(n==2&&nums[0]<nums[1]){
5            return 1;
6        }
7        for(int i=1;i<n;i++){
8            if(i==n-1&&nums[i]>nums[i-1]){
9                return i;
10            }
11            if(nums[i]>nums[i-1]&&nums[i]>nums[i+1]){
12                return i;
13            }
14        }
15        return 0;
16    }
17}