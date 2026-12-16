// Last updated: 16/12/2026, 14:04:41
1class Solution {
2    public int uniqueMorseRepresentations(String[] words) {
3        String[]code={".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};
4        Stack<String> st=new Stack<>();
5        String ns="";
6        for(int i=0;i<words.length;i++){
7            String s=words[i];
8            for(int j=0;j<s.length();j++){
9                ns+=code[((s.charAt(j))-'a')];
10            }
11            if(!st.contains(ns)){
12                st.push(ns);
13            }
14            ns=""; 
15        }
16        return st.size();
17    }
18}