// Last updated: 10/12/2026, 14:35:40
1class Solution {
2    public List<Integer> Row(int n) {
3        if(n==0){
4            List<Integer> li=new ArrayList<>();
5            return li;
6        }
7        if(n==1){
8            List<Integer> li=new ArrayList<>();
9            li.add(1);
10            return li; 
11        }
12        List<Integer> pli=Row(n-1);
13        List<Integer> nli=new ArrayList<>();
14        nli.add(1);
15        for(int i=1;i<n-1;i++){
16            nli.add(pli.get(i-1)+pli.get(i));
17        }
18        nli.add(1);
19        return nli;
20    }
21    public List<Integer> getRow(int n) {
22        return Row(n+1);
23    }
24}