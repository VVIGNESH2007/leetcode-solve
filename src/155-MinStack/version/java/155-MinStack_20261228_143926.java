// Last updated: 28/12/2026, 14:39:26
1class MinStack {
2    private Stack<Integer> st1;
3    private Stack<Integer> st2;
4    public MinStack() {
5        st1=new Stack<>();
6        st2=new Stack<>();
7    }
8    
9    public void push(int value) {
10        if(st2.isEmpty()||st2.peek()>=value){
11            st2.push(value);
12        }
13        st1.push(value);
14    }
15    
16    public void pop() {
17        if(!st1.isEmpty()&&!st2.isEmpty()&&st1.peek().equals(st2.peek())){
18            st1.pop();
19            st2.pop();
20        }else{
21            st1.pop();
22        }   
23    }
24    
25    public int top() {
26        return st1.peek();
27    }
28    
29    public int getMin(){
30        if(!st2.isEmpty()){
31            return st2.peek();
32        }
33        return st1.peek(); 
34    }
35}
36
37/**
38 * Your MinStack object will be instantiated and called as such:
39 * MinStack obj = new MinStack();
40 * obj.push(value);
41 * obj.pop();
42 * int param_3 = obj.top();
43 * int param_4 = obj.getMin();
44 */