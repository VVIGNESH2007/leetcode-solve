// Last updated: 16/12/2026, 12:20:15
1class Solution {
2    public int numJewelsInStones(String jewels, String stones) {
3        Stack<Character> st=new Stack<>();
4        for(int i=0;i<jewels.length();i++){
5            st.push(jewels.charAt(i));
6        }
7        int ans=0;
8        for(int i=0;i<stones.length();i++){
9            if(st.contains(stones.charAt(i))){
10                ans++;
11            }
12        }
13        return ans;
14    }
15}