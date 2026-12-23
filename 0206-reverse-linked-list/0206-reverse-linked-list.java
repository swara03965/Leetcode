class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;

        while(curr != null){

            ListNode next = curr.next;

            //move pointer to prev
            curr.next = prev;

            //move prev to curr
            prev = curr;

            //move curr to next
            curr = next;
        }
        return prev;
    }
}