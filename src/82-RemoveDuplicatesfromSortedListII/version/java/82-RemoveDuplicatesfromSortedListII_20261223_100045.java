// Last updated: 23/12/2026, 10:00:45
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
12    public ListNode deleteDuplicates(ListNode head) {
13        if(head==null)return null;
14        ListNode dummy=new ListNode(0);
15        dummy.next=head;
16        ListNode p1=dummy;
17        ListNode p2=head;
18        while(p2!=null&&p2.next!=null){
19            if(p2.val!=p2.next.val){
20                p1=p1.next;
21                p2=p2.next;
22            }else{
23                while(p2.next!=null&&p2.val==p2.next.val){
24                    p2=p2.next;
25                }
26                p1.next=p2.next;
27                p2=p1.next;
28            }
29        }
30        return dummy.next;
31    }
32}