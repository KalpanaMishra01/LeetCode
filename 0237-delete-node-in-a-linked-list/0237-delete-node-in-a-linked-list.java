/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) { val = x; }
 * }
 */
class Solution {
    public void deleteNode(ListNode node) {
        ListNode curr = node;   // point to node to be deleted
        ListNode curr2 = curr.next;     // posint to next node
        curr.val = curr2.val;       //copy val of next into curr node
        curr.next = curr.next.next;      // 
    }
}