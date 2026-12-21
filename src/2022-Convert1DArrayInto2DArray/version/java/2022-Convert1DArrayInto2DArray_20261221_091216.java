// Last updated: 21/12/2026, 09:12:16
1class Solution {
2    public int[][] construct2DArray(int[] original, int m, int n) {
3        int n1=original.length;
4        int[][]arr1={};
5        if(n1!=(m*n)){
6            return arr1;
7        }
8        int[][]arr=new int[m][n];
9        int k=0;
10        for(int i=0;i<m;i++){
11            for(int j=0;j<n;j++){
12                arr[i][j]=original[k++];
13            }
14        }
15        return arr;
16    }
17}