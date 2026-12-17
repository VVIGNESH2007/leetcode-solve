// Last updated: 17/12/2026, 14:33:31
1class Solution {
2    public int minQueenMoves(int[] source, int[] target) {
3        if((source[0]==target[0])&&(source[1]==target[1])){
4            return 0;
5        }
6        if((source[0]==target[0])||(source[1]==target[1])){
7            return 1;
8        }
9        if(Math.abs(source[0]-target[0])==Math.abs(source[1]-target[1])){
10            return 1;
11        }
12        return 2;
13    }
14}