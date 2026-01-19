package LeetCode;

/* Single linked list approach LeetCode#2
You are given two non-empty linked lists representing two non-negative integers.
The digits are stored in reverse order, and each of their nodes contains a single digit. Add the two numbers and return the sum as a linked list.
You may assume the two numbers do not contain any leading zero, except the number 0 itself.

 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }

Example 1:
    Input: l1 = [2,4,3], l2 = [5,6,4]
    Output: [7,0,8]
    Explanation: 342 + 465 = 807.
Example 2:
    Input: l1 = [0], l2 = [0]
    Output: [0]
Example 3:
    Input: l1 = [9,9,9,9,9,9,9], l2 = [9,9,9,9]
    Output: [8,9,9,9,0,0,0,1]
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
  }
public class AddTwoNumbers {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode intrimNode= new ListNode();
        ListNode resultNode = intrimNode;
        int total=0; int carry=0;

        while (l1.next != null || l2.next != null || carry != 0){
            total=carry;
            if (l1.next != null){
                total += l1.next.val;
                l1=l1.next;
            }

            if (l2.next != null){
                total += l2.next.val;
                l2= l2.next;
            }
            int num=total%10;
            carry=total/10;
            intrimNode.next=new ListNode(num);
            intrimNode=intrimNode.next;

        }


        return resultNode.next;
    }


    public static void main(String[] args) {
        AddTwoNumbers atn= new AddTwoNumbers();
        ListNode l1=new ListNode();
        ListNode templ1=l1;
        ListNode l2=new ListNode();
        ListNode templ2=l2;
//        for (int num: Arrays.asList(2,4,3)){
        for (int num: Arrays.asList(9,9,9,9,9,9,9)){
            templ1.next=new ListNode(num);
            templ1=templ1.next;
        }
//        for (int num: Arrays.asList(5,6,4)){
        for (int num: Arrays.asList(9,9,9,9)){
            templ2.next=new ListNode(num);
            templ2=templ2.next;
        }

        ListNode resultNode=atn.addTwoNumbers(l1,l2);
        List<Integer> resultArray=new ArrayList<>();
        while (resultNode!= null){
            resultArray.add(resultNode.val);
            resultNode=resultNode.next;
        }
        System.out.println(resultArray);

    }
}
