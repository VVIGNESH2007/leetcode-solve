// Last updated: 18/12/2026, 09:41:33
1class Solution {
2    public int findMin(int[] nums) {
3        int n=nums.length;
4        if(n==1){
5            return nums[0];
6        }
7        int i=0;
8        int j=n-1;
9        if(nums[i]<nums[j]){
10            return nums[i];
11        }
12        while(nums[i]>nums[j]){
13            j--;
14        }
15        return nums[j+1];
16    }
17}