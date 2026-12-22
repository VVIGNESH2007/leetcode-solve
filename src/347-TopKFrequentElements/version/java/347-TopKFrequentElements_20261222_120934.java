// Last updated: 22/12/2026, 12:09:34
1class Solution {
2    public int[] topKFrequent(int[] nums, int k) {
3        Map<Integer,Integer> mp=new HashMap<>();
4        for(int num:nums){
5            mp.put(num,mp.getOrDefault(num,0)+1);
6        }
7        PriorityQueue<Integer> pq=new PriorityQueue<>((a,b)-> mp.get(a)-mp.get(b));
8        for(int n:mp.keySet()){
9            pq.offer(n);
10            if(pq.size()>k){
11                pq.poll();
12            }
13        }
14        int[]ans=new int[pq.size()];
15        for(int i=0;i<ans.length;i++){
16            ans[i]=pq.poll();
17        }
18        return ans;
19    }
20}