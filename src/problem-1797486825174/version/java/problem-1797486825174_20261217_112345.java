// Last updated: 17/12/2026, 11:23:45
1class Solution {
2    public boolean isBoomerang(int[][] points) {
3        int x1=points[0][0];
4        int y1=points[0][1];
5        int x2=points[1][0];
6        int y2=points[1][1];
7        int x3=points[2][0];
8        int y3=points[2][1];
9        int a=(x2-x1)*(y3-y2);
10        int b=(x3-x2)*(y2-y1);
11        return(a!=b);
12    }
13}