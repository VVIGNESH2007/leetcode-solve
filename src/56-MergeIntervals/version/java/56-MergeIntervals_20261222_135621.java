// Last updated: 22/12/2026, 13:56:21
1class Solution {
2    public int[][] merge(int[][] intervals) {
3        Arrays.sort(intervals,(a,b)->a[0]-b[0]);
4        List<int[]> res=new ArrayList<>();
5        int[]current=intervals[0];
6        res.add(current);
7        for(int i=1;i<intervals.length;i++){
8            if(current[1]>=intervals[i][0]){
9                current[1]=Math.max(intervals[i][1],current[1]);
10            }else{
11                current=intervals[i];
12                res.add(current);
13            }
14        }
15        return res.toArray(new int[res.size()][]);
16    }
17}