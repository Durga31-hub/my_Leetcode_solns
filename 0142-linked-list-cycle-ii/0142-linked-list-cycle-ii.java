/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode h=head;
        HashMap<ListNode,Integer> mp=new HashMap<>();
        while(h!=null && !mp.containsKey(h)){
            mp.put(h,h.val);
            h=h.next;
        }
        return h;
    }
}