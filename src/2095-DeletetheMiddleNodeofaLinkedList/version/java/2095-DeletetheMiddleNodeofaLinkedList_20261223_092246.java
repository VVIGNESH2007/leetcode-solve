// Last updated: 23/12/2026, 09:22:46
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
12    public ListNode deleteMiddle(ListNode head) {
13        ListNode dummy=new ListNode(0);
14        dummy.next=head;
15        ListNode slow=dummy;
16        ListNode fast=head;
17        while(fast!=null&&fast.next!=null){
18            slow=slow.next;
19            fast=fast.next.next;
20        }
21        slow.next=slow.next.next;
22        return dummy.next;
23
24
25    }
26}