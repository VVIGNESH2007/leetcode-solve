// Last updated: 10/12/2026, 10:03:16
1class Solution {
2    public int[] arrayChange(int[] nums, int[][] operations) {
3        Map<Integer,Integer> mp=new HashMap<>();
4        int n=nums.length;
5        int m=operations.length;
6        for(int i=0;i<n;i++){
7            mp.put(nums[i],i);
8        }
9        for(int i=0;i<m;i++){
10            if(mp.containsKey(operations[i][0])){
11                nums[mp.get(operations[i][0])]=operations[i][1];
12                mp.put(operations[i][1],mp.get(operations[i][0]));
13            }
14        }
15        return nums;
16    }
17}