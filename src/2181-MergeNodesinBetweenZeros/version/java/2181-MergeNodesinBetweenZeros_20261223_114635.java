// Last updated: 23/12/2026, 11:46:35
1/**
2 * Definition for singly-linked list.
3 * public class ListNode {
4 *     int val;
5 *     ListNode next;
6 *     ListNode() {}
7 *     ListNode(int val) { this.val = val; }
8 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
9 * }
10 */
11class Solution {
12    public ListNode mergeNodes(ListNode head) {
13        ListNode temp=head.next;
14        Queue<Integer> q=new ArrayDeque<>();
15        int sum=0;
16        while(temp!=null){
17            if(temp.val!=0){
18                sum+=temp.val;
19            }else{
20                if(sum>0){
21                    q.offer(sum);
22                    sum=0;
23                }
24            }
25            temp=temp.next;
26        }
27        ListNode dummy=new ListNode(0);
28        ListNode h1=dummy;
29        while(!q.isEmpty()){
30            ListNode nn=new ListNode(q.poll());
31            h1.next=nn;
32            h1=nn;
33        }
34        return dummy.next;
35    }
36}