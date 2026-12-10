// Last updated: 10/12/2026, 11:06:56
1class Solution {
2    public boolean checkString(String s) {
3        if(!s.contains("a")){
4            return true;
5        }
6        if(!s.contains("b")){
7            return true;
8        }
9        int i=0;
10        int j=s.length()-1;
11        if(s.charAt(i)=='a'&&s.charAt(j)=='a'&&s.contains("b")){
12            return false;
13        }
14        if(s.charAt(i)=='b'&&s.charAt(j)=='b'&&s.contains("a")){
15            return false;
16        }
17        while(i<j){
18            if(s.charAt(i)=='b'&&s.charAt(j)=='a'){
19                return false;
20            }
21            i++;
22            j--;
23        }
24        return true;
25    }
26}