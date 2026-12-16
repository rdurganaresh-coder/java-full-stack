[← Back to Linked Lists](../../README.md)

# 🧩 #1721 — Swapping Nodes in a Linked List (Python)

## 📖 Problem Statement

You are given the `head` of a linked list, and an integer `k`.

Return _the head of the linked list after**swapping** the values of the _`k^th` _node from the beginning and the_`k^th` _node from the end (the list is**1-indexed**)._

**Example 1:**

![](../java/images/lc_1721_swapping_nodes_in_a_linked_list_img1.jpg)
    
    
    **Input:** head = [1,2,3,4,5], k = 2
    **Output:** [1,4,3,2,5]
    

**Example 2:**
    
    
    **Input:** head = [7,9,6,6,7,8,3,0,9,5], k = 5
    **Output:** [7,9,6,6,8,7,3,0,9,5]
    

**Constraints:**

  * The number of nodes in the list is `n`.
  * `1 <= k <= n <= 10^5`
  * `0 <= Node.val <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1721_SwappingNodesInALinkedList_test.py`](../../../../../../test/python/linked_list/lc_1721_swapping_nodes_in_a_linked_list/Solution1721_SwappingNodesInALinkedList_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution1721_SwappingNodesInALinkedList.py`](./Solution1721_SwappingNodesInALinkedList.py)

```python
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution1721_SwappingNodesInALinkedList:
    def swapNodes(self, head: Optional[ListNode], k: int) -> Optional[ListNode]:
        right_pointer = head
        for _ in range(1, k):
            right_pointer = right_pointer.next
        left_kth_node = right_pointer

        left_pointer = head
        while right_pointer is not None:
            right_kth_node = left_pointer
            right_pointer = right_pointer.next
            left_pointer = left_pointer.next

        left_kth_node.val, right_kth_node.val = right_kth_node.val, left_kth_node.val
        return head
```
