[← Back to Linked Lists](../../README.md)

# 🧩 #2816 — Double a Number Represented as a Linked List (Python)

## 📖 Problem Statement

You are given the `head` of a **non-empty** linked list representing a non-negative integer without leading zeroes.

Return _the_`head` _of the linked list after**doubling** it_.

**Example 1:**

![](../java/images/lc_2816_double_a_number_represented_as_a_linked_list_img1.png)
    
    
    **Input:** head = [1,8,9]
    **Output:** [3,7,8]
    **Explanation:** The figure above corresponds to the given linked list which represents the number 189. Hence, the returned linked list represents the number 189 * 2 = 378.
    

**Example 2:**

![](../java/images/lc_2816_double_a_number_represented_as_a_linked_list_img2.png)
    
    
    **Input:** head = [9,9,9]
    **Output:** [1,9,9,8]
    **Explanation:** The figure above corresponds to the given linked list which represents the number 999. Hence, the returned linked list reprersents the number 999 * 2 = 1998. 
    

**Constraints:**

  * The number of nodes in the list is in the range `[1, 10^4]`
  * `0 <= Node.val <= 9`
  * The input is generated such that the list represents a number that does not have leading zeros, except the number `0` itself.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2816_DoubleANumberRepresentedAsALinkedList_Approach1_test.py`](../../../../../../test/python/linked_list/lc_2816_double_a_number_represented_as_a_linked_list/Solution2816_DoubleANumberRepresentedAsALinkedList_Approach1_test.py) · [`Solution2816_DoubleANumberRepresentedAsALinkedList_Approach2_test.py`](../../../../../../test/python/linked_list/lc_2816_double_a_number_represented_as_a_linked_list/Solution2816_DoubleANumberRepresentedAsALinkedList_Approach2_test.py) · [`Solution2816_DoubleANumberRepresentedAsALinkedList_Approach3_test.py`](../../../../../../test/python/linked_list/lc_2816_double_a_number_represented_as_a_linked_list/Solution2816_DoubleANumberRepresentedAsALinkedList_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2816_DoubleANumberRepresentedAsALinkedList_Approach1.py`](./Solution2816_DoubleANumberRepresentedAsALinkedList_Approach1.py)

```python
class Solution2816_DoubleANumberRepresentedAsALinkedList_Approach1:
    def doubleIt(self, head: ListNode) -> ListNode:
        # Reverse the linked list
        reversed_list = self.reverse_list(head)
        # Initialize variables to track carry and previous node
        carry = 0
        current, previous = reversed_list, None

        # Traverse the reversed linked list
        while current:
            # Calculate the new value for the current node
            new_value = current.val * 2 + carry
            # Update the current node's value
            current.val = new_value % 10
            # Update carry for the next iteration
            carry = 1 if new_value > 9 else 0
            # Move to the next node
            previous, current = current, current.next

        # If there's a carry after the loop, add an extra node
        if carry:
            previous.next = ListNode(carry)

        # Reverse the list again to get the original order
        result = self.reverse_list(reversed_list)

        return result

    # Method to reverse the linked list
    def reverse_list(self, node: ListNode) -> ListNode:
        previous, current = None, node

        # Traverse the original linked list
        while current:
            # Store the next node
            next_node = current.next
            # Reverse the link
            current.next = previous
            # Move to the next nodes
            previous, current = current, next_node

        # Previous becomes the new head of the reversed list
        return previous
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2816_DoubleANumberRepresentedAsALinkedList_Approach2.py`](./Solution2816_DoubleANumberRepresentedAsALinkedList_Approach2.py)

```python
class Solution2816_DoubleANumberRepresentedAsALinkedList_Approach2:
    def doubleIt(self, head: Optional[ListNode]) -> Optional[ListNode]:
        # Initialize an empty list to store the values of the linked list
        values = []
        val = 0

        # Traverse the linked list and push its values onto the list
        while head is not None:
            values.append(head.val)
            head = head.next

        new_tail = None

        # Iterate over the list of values and the carryover
        while values or val != 0:
            # Create a new ListNode with value 0 and the previous tail as its next node
            new_tail = ListNode(0, new_tail)

            # Calculate the new value for the current node
            # by doubling the last digit, adding carry, and getting the remainder
            if values:
                val += values.pop() * 2
            new_tail.val = val % 10
            val //= 10

        # Return the tail of the new linked list
        return new_tail
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2816_DoubleANumberRepresentedAsALinkedList_Approach3.py`](./Solution2816_DoubleANumberRepresentedAsALinkedList_Approach3.py)

```python
class Solution2816_DoubleANumberRepresentedAsALinkedList_Approach3:
    # To compute twice the value of each node's value and propagate carry
    def twice_of_val(self, head: Optional[ListNode]) -> int:
        # Base case: if head is None, return 0
        if not head:
            return 0

        # Double the value of current node and add the result of next nodes
        doubled_value = head.val * 2 + self.twice_of_val(head.next)

        # Update current node's value with the units digit of the result
        head.val = doubled_value % 10

        # Return the carry (tens digit of the result)
        return doubled_value // 10

    def doubleIt(self, head: Optional[ListNode]) -> Optional[ListNode]:
        carry = self.twice_of_val(head)

        # If there's a carry, insert a new node at the beginning with the carry value
        if carry:
            head = ListNode(carry, head)

        # Return the head of the updated linked list
        return head
```
