// Last updated: 16/12/2026, 12:38:37
1class Solution {
2    public boolean rotateString(String s, String goal) {
3        int sc=s.length();
4        int gc=goal.length();
5        if(sc!=gc){
6            return false;
7        }
8        s=s+s;
9        return s.contains(goal); 
10    }
11}