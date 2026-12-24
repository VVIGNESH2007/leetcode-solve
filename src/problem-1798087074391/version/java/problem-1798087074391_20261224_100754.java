// Last updated: 24/12/2026, 10:07:54
1class Solution {
2    public String convert(String s, int numRows) {
3        if(numRows==1)return s;
4        String[] arr=new String[numRows];
5        Arrays.fill(arr,"");
6        int flag=0;
7        int in=0;
8        for(char ch:s.toCharArray()){
9            arr[in]+=ch;
10            if(in==0){
11                flag=0;
12            }
13            if(in==numRows-1){
14                flag=1;
15            }
16            if(flag==0){
17                in++;
18            }else if(flag==1){
19                in--;
20            }
21        }
22        String ans="";
23        for(String s1:arr){
24            ans+=s1;
25        }
26        return ans;
27    }
28}