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
        PriorityQueue<ListNode> pq=new PriorityQueue<>((a,b)->a.val-b.val);
         ListNode ans=null,tail=ans;
         if(lists.length==0)return ans;
        for(ListNode i:lists){
            if(i==null)continue;
            pq.add(i);
        }
        while(!pq.isEmpty()){
            ListNode q=pq.remove();
            if(ans==null){
                ans=q;
                tail=q;
            }
            else{
                tail.next=q;
                tail=q;
            }
            if(q.next!=null){
                pq.add(q.next);
            }
        }
        return ans;
    }
}