// Last updated: 22/12/2026, 09:31:43
1class Solution {
2    public int minDeletion(String s, int k) {
3        int u=0;
4        int[]al=new int[26];
5        for(int i=0;i<s.length();i++){
6            if(al[s.charAt(i)-'a']==0){
7                al[s.charAt(i)-'a']++;
8                u++;
9            }else{
10                al[s.charAt(i)-'a']++;
11            }
12        }
13        Arrays.sort(al);
14        int ans=0;
15        int j=25-k;
16        while(al[j]!=0){
17            ans+=al[j];
18            j--;
19        }
20        return ans;
21    }
22}