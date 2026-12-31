class Solution {
    public ListNode merge(ListNode left,ListNode right){
        ListNode dummy = new ListNode(-1);
        ListNode tail = dummy;

        while(left != null && right != null){
            if(left.val <= right.val){
                tail.next = left;
                left = left.next;
                tail = tail.next;
            }
            else{
                tail.next = right;
                right = right.next;
                tail = tail.next;
            }

            if(left != null){
                tail.next = left;
            }

            else{
                tail.next = right;
            }
        }

        return dummy.next;
    }
    public ListNode sortList(ListNode head) {
        //Base cond
        if(head == null || head.next == null){
            return head;
        }

        //two pointers to divide the list
        ListNode slow = head;
        ListNode fast = head.next;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        //divide secondhalf
        ListNode secondHalf = slow.next;
        slow.next = null;

        //sort the divided list 
        ListNode left = sortList(head);
        ListNode right = sortList(secondHalf);

        //merge entire list
        return merge(left,right);
    }
}