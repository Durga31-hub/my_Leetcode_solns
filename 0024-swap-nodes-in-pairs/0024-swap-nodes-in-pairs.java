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
    public ListNode swapPairs(ListNode head) {
        ListNode h=head;
        if(h==null||h.next==null)return h;
        ListNode l=null,f=null,s=null,th=null,nh=null;
        while(h!=null && h.next!=null){
            f=h;
            s=f.next;
            if(nh==null)nh=s;
            if(s!=null)th=s.next;
            if(s!=null)s.next=f;
            f.next=th;
            if(l!=null)l.next=s;
            l=f;
            h=th;
        }
        return nh;
    }
}