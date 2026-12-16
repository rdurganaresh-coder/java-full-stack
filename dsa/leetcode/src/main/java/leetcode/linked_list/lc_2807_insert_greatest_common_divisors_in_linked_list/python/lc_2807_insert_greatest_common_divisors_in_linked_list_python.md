[← Back to Linked Lists](../../README.md)

# 🧩 #2807 — Insert Greatest Common Divisors in Linked List (Python)

## 📖 Problem Statement

Given the head of a linked list `head`, in which each node contains an integer value.

Between every pair of adjacent nodes, insert a new node with a value equal to the **greatest common divisor** of them.

Return _the linked list after insertion_.

The **greatest common divisor** of two numbers is the largest positive integer that evenly divides both numbers.

**Example 1:**

![](../java/images/lc_2807_insert_greatest_common_divisors_in_linked_list_img1.png)
    
    
    **Input:** head = [18,6,10,3]
    **Output:** [18,6,6,2,10,1,3]
    **Explanation:** The 1^st diagram denotes the initial linked list and the 2^nd diagram denotes the linked list after inserting the new nodes (nodes in blue are the inserted nodes).
    - We insert the greatest common divisor of 18 and 6 = 6 between the 1^st and the 2^nd nodes.
    - We insert the greatest common divisor of 6 and 10 = 2 between the 2^nd and the 3^rd nodes.
    - We insert the greatest common divisor of 10 and 3 = 1 between the 3^rd and the 4^th nodes.
    There are no more adjacent nodes, so we return the linked list.
    

**Example 2:**

![](../java/images/lc_2807_insert_greatest_common_divisors_in_linked_list_img2.png)
    
    
    **Input:** head = [7]
    **Output:** [7]
    **Explanation:** The 1^st diagram denotes the initial linked list and the 2^nd diagram denotes the linked list after inserting the new nodes.
    There are no pairs of adjacent nodes, so we return the initial linked list.
    

**Constraints:**

  * The number of nodes in the list is in the range `[1, 5000]`.
  * `1 <= Node.val <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach1_test.py`](../../../../../../test/python/linked_list/lc_2807_insert_greatest_common_divisors_in_linked_list/Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach1_test.py) · [`Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach2_test.py`](../../../../../../test/python/linked_list/lc_2807_insert_greatest_common_divisors_in_linked_list/Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach1.py`](./Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach1.py)

```python
class Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach1:
    def insertGreatestCommonDivisors(
        self, head: Optional[ListNode]
    ) -> Optional[ListNode]:
        # Helper method to calculate the greatest common divisor using the Euclidean algorithm
        def _calculate_gcd(a, b):
            while b != 0:
                a, b = b, a % b
            return a

        # If the list contains only one node, return the head as no insertion is needed
        if not head.next:
            return head

        # Initialize pointers to traverse the list
        node1 = head
        node2 = head.next

        # Traverse the linked list
        while node2:
            gcd_value = _calculate_gcd(node1.val, node2.val)
            gcd_node = ListNode(gcd_value)

            # Insert the GCD node between node1 and node2
            node1.next = gcd_node
            gcd_node.next = node2

            # Move to the next pair of nodes
            node1 = node2
            node2 = node2.next

        return head
```

### 🐍 Python 2: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach2.py`](./Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach2.py)

#### 📝 Explanation

**Intuition**

Looking at this problem, I need to insert nodes between every pair of adjacent nodes, where each new node contains the GCD of the pair. I'll traverse the list, calculate GCDs for adjacent pairs, and insert new nodes. The tricky part is managing pointers correctly so I don't lose track of the list structure.

**Approach**

I'm using helper functions for cleaner code:
1. Define `insert_after(prev, new_val)` helper:
   - Create a new node with the given value
   - Insert it between prev and prev.next by adjusting pointers
   - new_node.next points to prev.next
   - prev.next points to new_node
2. Define `iterl(head)` to traverse and insert:
   - Start with curr pointing to head
   - While curr and curr.next exist (need pairs):
     * Calculate GCD of curr.val and curr.next.val using math.gcd
     * Insert new node with GCD value after curr
     * Move curr two steps forward (curr.next.next) to skip the newly inserted node
3. Call iterl(head) to perform all insertions
4. Return the modified head

Moving by two nodes after each insertion ensures we process original pairs, not newly inserted nodes.

**Complexity**

- Time complexity: $$O(n \cdot \log(\min(a, b)))$$
  where n is the number of nodes and a, b are typical node values. We visit n-1 pairs, and each GCD calculation takes O(log(min(a,b))) time.

- Space complexity: $$O(n)$$
  We create n-1 new nodes to insert between the original n nodes, resulting in approximately 2n-1 total nodes.

_Explanation source: [original post](https://leetcode.com/problems/insert-greatest-common-divisors-in-linked-list/solutions/7454982/)_

```python
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

import math

class Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach2:
    def insertGreatestCommonDivisors(self, head):   
        def iterl(head):
            curr = head
            while curr is not None and curr.next is not None:
                new_gcd = math.gcd(curr.val, curr.next.val)
                insert_after(curr, new_gcd)
                curr = curr.next.next

        def insert_after(prev, new_val):
            if prev is None:
                return

            new_node = ListNode(new_val)
            new_node.next = prev.next
            prev.next = new_node

        iterl(head)
        return head
```
