// Last updated: 21/12/2026, 09:32:03
1class Solution {
2    public int[][] construct2DArray(int[] original, int m, int n) {
3        int n1=original.length;
4        int[][]arr1={};
5        if(n1!=(m*n)){
6            return arr1;
7        }
8        int[][]arr=new int[m][n];
9        for(int i=0;i<n1;i++){
10            arr[(i/n)][(i%n)]=original[i];
11        }
12        return arr;
13    }
14}