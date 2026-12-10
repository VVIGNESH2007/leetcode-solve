// Last updated: 10/12/2026, 13:57:23
1class Solution {
2    public List<List<Integer>> generate(int numRows) {
3        List<List<Integer>> res=new ArrayList<>();
4        if(numRows==0){
5            return res;
6        }
7        List<Integer> fr=new ArrayList<>();
8        fr.add(1);
9        res.add(fr);
10        for(int i=1;i<numRows;i++){
11            List<Integer> pli=res.get(i-1);
12            List<Integer> nli=new ArrayList<>();
13            nli.add(1);
14            for(int j=1;j<i;j++){
15                nli.add(pli.get(j)+pli.get(j-1));
16            }
17            nli.add(1);
18            res.add(nli);
19        }
20        return res;
21    }
22}
23