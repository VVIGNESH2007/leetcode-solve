// Last updated: 17/12/2026, 10:55:36
1class Solution {
2    public int passThePillow(int n, int time) {
3        if(n==time){
4            return time-1;
5        }
6        if(n>time){
7            return time+1;
8        }
9        int c=0;
10        if(n==2){
11            return (time%2)+1;
12        }
13        while(time>=n){
14            time=time-(n-1);
15            c++;
16        }
17        if(c%2==0){
18            return time+1;
19        }
20        return n-time;
21    }
22}