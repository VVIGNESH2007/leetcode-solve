// Last updated: 28/12/2026, 14:17:31
1class Solution {
2    public String reverseWords(String s) {
3        String[]words=s.trim().split(" ");
4        StringBuilder sb=new StringBuilder();
5        for(int i=0;i<words.length;i++){
6            words[i]=new StringBuilder(words[i]).reverse().toString();
7        }
8        return String.join(" ",words);
9    }
10}