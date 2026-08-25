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
    public ListNode mergeKLists(ListNode[] lists) {
        List<Integer> x=new ArrayList<>();
        for(ListNode i:lists){
            ListNode q=i;
            while(q!=null){
                x.add(q.val);
                q=q.next;
            }
        }
        Collections.sort(x);
        ListNode h=null,t=h;
        for(int i:x){
            ListNode q=new ListNode(i);
            if(h==null){
                h=q;
                t=q;
            }
            else{ 
                t.next=q;
                t=q;
            }
        }
        return h;
    }
}