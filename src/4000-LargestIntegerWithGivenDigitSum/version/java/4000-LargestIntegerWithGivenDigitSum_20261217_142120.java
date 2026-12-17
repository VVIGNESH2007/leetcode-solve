// Last updated: 17/12/2026, 14:21:20
1class Solution {
2    public int largestInteger(int n, int s) {
3        if(s==0){
4            return 0;
5        }
6        if(n==1&&s<10){
7            return s;
8        }
9        int c=s/9;
10        int ans=0;
11        int sum=0;
12        for(int i=0;i<c;i++){
13            ans=(ans*10)+9;
14            sum+=9;
15        }
16        if(sum==s&&c==n){
17            return ans;
18        }
19        int rem=s-sum;
20        if(rem<0){
21            return -1;
22        }
23        ans=(ans*10)+rem;
24        c++;
25        
26        while(c<n){
27            ans=ans*10;
28            c++;
29        }
30        if(c>n){
31            return -1;
32        }
33        return ans;
34
35    }
36}