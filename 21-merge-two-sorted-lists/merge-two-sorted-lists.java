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
    public ListNode mergeTwoLists(ListNode h1, ListNode h2) {
        if(h1==null && h2==null)return null;
        if(h1==null && h2!=null)return h2;
        if(h2==null && h1!=null)return h1;
        ListNode head=h1;
        while(h1!=null && h2!=null){
            if(h1!=null && h2!=null){
                if(h1.val<h2.val){
                    h1=h1.next;
                }
                
                else{
                    ListNode t=null;
                    if(h1.next!=null)t=h1.next;
                    int temp=h1.val;
                    h1.val=h2.val;
                    h2=h2.next;
                    ListNode nextnode=new ListNode(temp);
                    h1.next=nextnode;
                    if(t!=null)nextnode.next=t;
                    h1=nextnode;
                }
            }
            if(h1==null){
                    ListNode curr=head;
                    while(curr.next!=null){
                        curr=curr.next;
                    }
                    curr.next=h2;
                    return head;
                }
            else if(h2==null){
                return head;
            }
            else if(h1==null){
                h1=h2;
                return head;
            }
        }
        return head;
    }
}