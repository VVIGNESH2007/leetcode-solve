// Last updated: 24/12/2026, 11:07:33
1class Solution {
2    public boolean check(int mid,int[] piles,int h){
3        int speed=mid;
4        int time=0;
5        for(int n:piles){
6            time+=(n+speed-1)/speed;
7        }
8        return h>=time;
9    }
10    public int minEatingSpeed(int[] piles, int h) {
11        int r=piles[0];
12        for(int n:piles){
13            r=Math.max(r,n);
14        }
15        int l=1;
16        while(l<r){
17            int mid=(l+r)/2;
18            if(check(mid,piles,h)){
19                r=mid;
20            }else{
21                l=mid+1;
22            }
23        }
24        return l;
25    }
26}