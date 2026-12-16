# Last updated: 16/12/2026, 13:42:59
1class Solution(object):
2    def rotateString(self, s, goal):
3        if len(s)!=len(goal):
4            return False
5        else:
6            temp=s+s
7            if goal in temp:
8                return True
9            else:
10                return False        
11
12       