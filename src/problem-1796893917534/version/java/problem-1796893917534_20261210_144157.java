// Last updated: 10/12/2026, 14:41:57
1class Solution {
2    public List<Integer> getRow(int n) {
3        if(n==0){
4            List<Integer> li=new ArrayList<>();
5            li.add(1);
6            return li; 
7        }
8        List<Integer> pli=getRow(n-1);
9        List<Integer> nli=new ArrayList<>();
10        nli.add(1);
11        for(int i=1;i<n;i++){
12            nli.add(pli.get(i-1)+pli.get(i));
13        }
14        nli.add(1);
15        return nli;
16    }
17}