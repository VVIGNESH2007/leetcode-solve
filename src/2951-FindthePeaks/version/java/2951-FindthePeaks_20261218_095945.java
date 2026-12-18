// Last updated: 18/12/2026, 09:59:45
1class Solution {
2    public List<Integer> findPeaks(int[] mountain) {
3        List<Integer> li=new ArrayList<>();
4        int n=mountain.length;
5        // if(n==2&&nums[0]<nums[1]){
6        //     return 1;
7        // }
8        for(int i=1;i<n-1;i++){
9            // if(i==n-1&&nums[i]>nums[i-1]){
10            //     return i;
11            // }
12            if(mountain[i]>mountain[i-1]&&mountain[i]>mountain[i+1]){
13                li.add(i);
14            }
15        }
16        return li;
17    }
18}