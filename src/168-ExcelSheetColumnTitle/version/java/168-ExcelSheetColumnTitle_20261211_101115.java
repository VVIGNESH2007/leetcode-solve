// Last updated: 11/12/2026, 10:11:15
1class Solution {
2    public String convertToTitle(int n) {
3        StringBuilder sb=new StringBuilder();
4        while(n>0){
5            n--;
6            int r=n%26;
7            sb.append((char)('A'+r));
8            n=n/26;
9        }
10        return sb.reverse().toString();
11    }
12}