class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        //create a dummy node
        ListNode dummy = new ListNode(-1);
        ListNode ansHead = dummy;
        ListNode ansTail = dummy;

        //add list1 elements if they are smaller
        while(list1 != null && list2 != null){
        if(list1.val < list2.val){
            ansTail.next = list1;
            list1 = list1.next;
            ansTail = ansTail.next;
        }
        else{
            ansTail.next = list2;
            list2 = list2.next;
            ansTail = ansTail.next;
        }
        
    }

        //if list1 elements are conusumed and list2 are rest add other
        if(list1 != null){
            ansTail.next = list1;
        }

        //if list2 elements are not conusumed and list1 is then
        if(list2 != null){
            ansTail.next = list2;
        }

        //move head to original list which is merged
        ansHead = ansHead.next;

        return dummy.next;

    }
}








