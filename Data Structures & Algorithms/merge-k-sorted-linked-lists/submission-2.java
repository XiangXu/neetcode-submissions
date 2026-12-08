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
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists == null || lists.length == 0) {
            return null;
        }

        return divide(lists, 0, lists.length - 1);
    }

    private ListNode divide(ListNode[] lists, int s, int e) {
        if(e - s <= 0) {
            //只剩下一个数组了
            return lists[s];
        }
        int m = s + (e - s) / 2;
        ListNode left = divide(lists, s, m);
        ListNode right = divide(lists, m + 1, e);
        return mergeTwo(left, right);
    }

    private ListNode mergeTwo(ListNode left, ListNode right) {
        ListNode dummyHead = new ListNode(0);
        ListNode curr = dummyHead;
        while(left != null && right != null) {
            if(left.val < right.val) {
                curr.next = left;
                left = left.next;
            }
            else {
                curr.next = right;
                right = right.next;
            }
            curr = curr.next;
        }

        curr.next = (left != null) ? left : right;

        return dummyHead.next;
    }
}
