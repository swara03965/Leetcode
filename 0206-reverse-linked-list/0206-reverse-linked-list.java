class Solution {
    public ListNode solve(ListNode prev,ListNode curr){
        //B.C
        if(curr == null){
            return prev;
        }

        //one case solve
        ListNode next = curr.next;
        curr.next = prev;
        prev = curr;
        curr = next;

        //rest recursion
        return solve(prev,curr);
    }
    
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;

        ListNode ans = solve(prev,curr);
        return ans;

        // ListNode prev = null;
        // ListNode curr = head;

        // while(curr != null){

        //     ListNode next = curr.next;

        //     //move pointer to prev
        //     curr.next = prev;

        //     //move prev to curr
        //     prev = curr;

        //     //move curr to next
        //     curr = next;
        // }
        // return prev;
    }
}