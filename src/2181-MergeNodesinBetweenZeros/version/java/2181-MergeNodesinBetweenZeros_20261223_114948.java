// Last updated: 23/12/2026, 11:49:48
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
14        ListNode dummy=new ListNode(0);
15        ListNode h1=dummy;
16        int sum=0;
17        while(temp!=null){
18            if(temp.val!=0){
19                sum+=temp.val;
20            }else{
21                ListNode nn=new ListNode(sum);
22                h1.next=nn;
23                h1=nn;
24                sum=0;
25            }
26            temp=temp.next;
27        }
28        return dummy.next;
29    }
30}