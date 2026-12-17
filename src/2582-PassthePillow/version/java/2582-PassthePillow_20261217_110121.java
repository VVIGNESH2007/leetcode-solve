// Last updated: 17/12/2026, 11:01:21
1class Solution {
2    public int passThePillow(int n, int time) {
3        int com=time/(n-1);
4        int remain=time%(n-1);
5        if(com%2==0){
6            return remain+1;
7        }else{
8            return n-remain;
9        }
10    }
11}