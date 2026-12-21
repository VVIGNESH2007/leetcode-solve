// Last updated: 21/12/2026, 09:49:03
1class Solution {
2    public boolean searchMatrix(int[][] matrix, int target) {
3        int n=matrix.length;
4        int m=matrix[0].length;
5        int i=0;
6        int j=m-1;
7        while(i<n&&j>=0){
8            if(matrix[i][j]<target){
9                i++;
10            }
11            else{
12                if(matrix[i][j]==target){
13                    return true;
14                }
15                j--;
16            }
17        }
18        return false;
19    }
20}