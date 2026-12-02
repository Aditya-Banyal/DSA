/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public void reorderList(ListNode head) {
        if(head==null)return;
        Deque<Integer>st=new ArrayDeque<>();
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode temp=slow;
        slow=slow.next;
        while(slow!=null){
            st.push(slow.val);
            slow=slow.next;
        }
        temp.next=null;
        ListNode h=head;
        while(h!=null && !st.isEmpty()){
            ListNode future=null;
            if(h.next!=null){future=h.next;}
            if(!st.isEmpty()){
                ListNode newNode=new ListNode(st.pop());
                h.next=newNode;
                newNode.next=future;
                h=future;
            }

        }

    }
}