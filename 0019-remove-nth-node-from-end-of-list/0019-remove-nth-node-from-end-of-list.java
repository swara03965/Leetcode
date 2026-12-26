class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        
       ListNode dummy = new ListNode(-1);
       dummy.next = head;

        ListNode prev = dummy;
        ListNode curr = dummy;

       for(int i = 0; i <= n; i++){
        curr = curr.next;
       } 

       //move window
       while(curr != null){
        prev = prev.next;
        curr = curr.next;
       }

       // Delete the target node
       prev.next = prev.next.next;

       return dummy.next;
    }
}