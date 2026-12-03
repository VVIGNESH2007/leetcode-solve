// Last updated: 03/12/2026, 14:36:07
1class Solution {
2    public int[] dailyTemperatures(int[] temperatures) {
3        Stack<Integer>st=new Stack<>();
4        int n=temperatures.length;
5        int[] ans=new int[n];
6        for(int i=0;i<n;i++){
7            int cday=temperatures[i];
8            while(st.size()>0&&temperatures[st.peek()]<cday){
9                int pday=st.pop();
10                ans[pday]=i-pday;
11            }
12            st.push(i);
13        }
14        return ans;
15    }
16}