// Last updated: 10/12/2026, 14:20:15
1class Solution {
2    public List<List<Integer>> generate(int n) {
3        if(n==0){
4            List<List<Integer>> res=new ArrayList<>();
5            return res;
6        }
7        if(n==1){
8            List<List<Integer>> res=new ArrayList<>();
9            List<Integer> li=new ArrayList<>();
10            li.add(1);
11            res.add(li);
12            return res;
13        }
14        List<List<Integer>> res=generate(n-1);
15        List<Integer> nli=new ArrayList<>();
16        nli.add(1);
17        for(int i=1;i<n-1;i++){
18            nli.add(res.get(n-2).get(i)+res.get(n-2).get(i-1));
19        }
20        nli.add(1);
21        res.add(nli);
22        return res;
23        
24    }
25}
26