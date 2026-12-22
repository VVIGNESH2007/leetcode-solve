// Last updated: 22/12/2026, 14:59:50
1class Solution {
2    public List<String> topKFrequent(String[] words, int k) {
3        Map<String,Integer> mp=new HashMap<>();
4        
5        for(String s:words){
6            mp.put(s,mp.getOrDefault(s,0)+1);
7        }
8        PriorityQueue<String> pq=new PriorityQueue<>((a,b)->{
9            if(mp.get(a).equals(mp.get(b))){
10                return b.compareTo(a);
11            }
12            return mp.get(a)-mp.get(b);
13            }
14        );
15        for(String s:mp.keySet()){
16            pq.offer(s);
17            if(pq.size()>k){
18                pq.poll();
19            }
20        }
21        List<String> li=new ArrayList<>();
22        while(!pq.isEmpty()){
23            li.add(pq.poll());
24        }
25        Collections.reverse(li);
26        return li;
27    }
28}