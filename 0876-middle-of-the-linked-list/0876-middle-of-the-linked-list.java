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

    int length(ListNode head){
        ListNode temp = head;
        int count = 0;

        while(temp != null){
            count++;
            temp = temp.next;
        }
        return count;
    }

    public ListNode middleNode(ListNode head) {
        ListNode temp = head;
        int length = length(head);
        int mid = 1;
        if(length % 2 == 0){
            mid = (length / 2) + 1;
        }else{
            mid = (length + 1) / 2;
        }
        int pos = 1;
        while(temp != null){
            if(mid == pos){
                return temp;
            }
            pos++;
            temp = temp.next;
        }
        return head;
    }
}