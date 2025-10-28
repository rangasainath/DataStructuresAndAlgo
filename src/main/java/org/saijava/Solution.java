package org.saijava;

public class Solution
 {
     public static void main(String args[]) {
     ListNode ln = new ListNode(5);


     }


        public ListNode swapPairs(ListNode head)
        {
            ListNode ln = new ListNode();
            ListNode ln1 = new ListNode();
            if(head.next == null)
            {
                return head;
            }
            // ln1.next = head.next;
            // head.next=
            ln.val= head.val;
            head.val= head.next.val;
            head.next.val = ln.val;
            head =head.next;
            if(head.next != null)
            {
                head=head.next;
                swapPairs(head);
            }


            return head;
        }
    }

