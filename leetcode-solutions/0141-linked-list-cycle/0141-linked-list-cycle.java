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
    public boolean hasCycle(ListNode head) {
        ListNode F=head;
        ListNode S=head;
        while( F!=null && F.next!=null){
            S=S.next;
            F=F.next.next;
            if(S==F){
                return true;
            }
        }
        return false;
    }
}