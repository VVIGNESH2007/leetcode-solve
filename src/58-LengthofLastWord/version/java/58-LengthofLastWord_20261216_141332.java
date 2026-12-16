// Last updated: 16/12/2026, 14:13:32
1class Solution {
2    public int lengthOfLastWord(String s) {
3        int i=s.length()-1;
4        while(s.charAt(i)==' '){
5            i--;
6        }
7        if(!s.contains(" ")){
8            return s.length();
9        }
10        int ans=0;
11        while(i>=0&&s.charAt(i)!=' '){
12            i--;
13            ans++;
14        }
15        return ans;
16    }
17}