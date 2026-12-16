# Last updated: 16/12/2026, 15:55:13
1class Solution(object):
2    def isPalindrome(self, x):
3        if x<0:
4            return False
5        n=x
6        sum=0
7        while n!=0:
8            l=n%10
9            sum=(sum*10)+l
10            n=n/10
11        return sum==x
12
13
14
15        