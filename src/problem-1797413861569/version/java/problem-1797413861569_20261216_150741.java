// Last updated: 16/12/2026, 15:07:41
1class Solution {
2    public int[] numberOfLines(int[] widths, String s) {
3        int sum=0;
4        int c=0;
5        for(int i=0;i<s.length();i++){
6            if(sum+widths[(s.charAt(i))-'a']>100){
7                sum=0;
8                c++;
9            }
10            sum+=widths[(s.charAt(i))-'a'];        
11        }
12        int[]arr=new int[2];
13        arr[0]=c+1;
14        arr[1]=sum;
15        return arr;
16    }
17}