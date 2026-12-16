# Last updated: 16/12/2026, 12:22:23
1class Solution(object):
2    def numJewelsInStones(self, jewels, stones):
3        count=0
4        for i in stones:
5            if i in jewels:
6                count+=1
7        return count
8        