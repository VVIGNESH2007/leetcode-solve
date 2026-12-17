// Last updated: 17/12/2026, 09:29:08
1class Solution {
2    public int clumsy(int n) {
3        Stack<Integer> st=new Stack<>();
4        if(n<3){
5            return n;
6        }
7        int mul=n*(n-1);
8        int div=mul/(n-2);
9        st.push(div);
10        st.push(n-3);
11        n=n-4;
12        while(n>0){
13            if(n<3){
14               st.push(-1*n);
15               break;
16            }
17            mul=n*(n-1);
18            div=mul/(n-2);
19            st.push(-1*div);
20            st.push(n-3);
21            n=n-4;
22        }
23        int ans=0;
24        while(!st.isEmpty()){
25            ans+=st.pop();
26        }
27        return ans;
28    }
29}