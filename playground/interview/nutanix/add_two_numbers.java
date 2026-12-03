/*
Add Two Numbers

Problem: Two numbers are represented as linked lists (digits in reverse order —
head is least significant digit). Add them and return the sum as a linked list.

Example:
(2 -> 4 -> 3) + (5 -> 6 -> 4) = 7 -> 0 -> 8
(i.e., 342 + 465 = 807)

Key Logic:
- Initialize carry = 0
- Traverse both lists with pointers
- At each step: sum = val1 + val2 + carry
- Create new node with (sum % 10), update carry = sum / 10
- Handle cases where one list is shorter (treat missing as 0)
- Continue while either list has nodes OR carry remains

Time Complexity: O(max(M, N))
*/

public class AddTwoNumbers {
    public static void main(String[] args) {
        // TODO: implement addTwoNumbers
    }
}
