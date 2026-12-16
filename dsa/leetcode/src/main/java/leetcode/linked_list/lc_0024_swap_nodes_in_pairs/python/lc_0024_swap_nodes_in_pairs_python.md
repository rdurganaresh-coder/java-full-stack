[← Back to Linked Lists](../../README.md)

# 🧩 #24 — Swap Nodes in Pairs (Python)

## 📖 Problem Statement

Given a linked list, swap every two adjacent nodes and return its head. You must solve the problem without modifying the values in the list's nodes (i.e., only nodes themselves may be changed.)

**Example 1:**

**Input:** head = [1,2,3,4]

**Output:** [2,1,4,3]

**Explanation:**

![](../java/images/lc_0024_swap_nodes_in_pairs_img1.jpg)

**Example 2:**

**Input:** head = []

**Output:** []

**Example 3:**

**Input:** head = [1]

**Output:** [1]

**Example 4:**

**Input:** head = [1,2,3]

**Output:** [2,1,3]

**Constraints:**

  * The number of nodes in the list is in the range `[0, 100]`.
  * `0 <= Node.val <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0024_SwapNodesInPairs_Approach1_test.py`](../../../../../../test/python/linked_list/lc_0024_swap_nodes_in_pairs/Solution0024_SwapNodesInPairs_Approach1_test.py) · [`Solution0024_SwapNodesInPairs_Approach2_test.py`](../../../../../../test/python/linked_list/lc_0024_swap_nodes_in_pairs/Solution0024_SwapNodesInPairs_Approach2_test.py)

### 🐍 Python 1: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0024_SwapNodesInPairs_Approach1.py`](./Solution0024_SwapNodesInPairs_Approach1.py)

#### 📝 Explanation

**Intuition**

1. The task involves modifying the structure of the linked list by changing the `next` pointers of the nodes.
2. For every two adjacent nodes:
   - Swap their order.
   - Update the `next` pointers so that the swapped nodes are correctly linked.
3. Continue the process for all pairs of adjacent nodes until the end of the list.

---

**Algorithm**

**Steps**

1. **Base Cases**:
   - If the list is empty (`head == nullptr`) or has only one node (`head->next == nullptr`), return the head as no swapping is possible.

2. **Initialization**:
   - Create a dummy node before the head to simplify edge case handling (e.g., when swapping the first two nodes).
   - Let `prev` point to the dummy node and `curr` point to the head.

3. **Iterate and Swap**:
   - While there are at least two nodes remaining (`curr` and `curr->next`):
     1. Identify the two nodes to swap: `curr` (first node) and `curr->next` (second node).
     2. Update `prev->next` to point to `curr->next` (second node).
     3. Update `curr->next` to point to the node after `curr->next` (third node or `nullptr`).
     4. Update `curr->next->next` (second node) to point to `curr` (first node).
     5. Move `prev` to `curr` and `curr` to `curr->next`.

4. **Return the Modified List**:
   - Return `dummy->next` as the new head of the swapped list.

---

**Complexity**

- **Time Complexity**: \( O(n) \)
  - We traverse each node once, and each pair is processed in \( O(1) \).
- **Space Complexity**: \( O(1) \)
  - Only pointers are used for manipulation; no additional space is needed.

---

**Implementation** Yeh**

**C++**

---

**Java**

---

**Python 3**

---

**Examples**

**Example 1**

- **Input**: `head = [1,2,3,4]`
- **Process**:
  - Swap `1` and `2`: `2 -> 1 -> 3 -> 4`
  - Swap `3` and `4`: `2 -> 1 -> 4 -> 3`
- **Output**: `[2,1,4,3]`

**Example 2**

- **Input**: `head = []`
- **Output**: `[]`

**Example 3**

- **Input**: `head = [1]`
- **Output**: `[1]`

**Example 4**

- **Input**: `head = [1,2,3]`
- **Process**:
  - Swap `1` and `2`: `2 -> 1 -> 3`
- **Output**: `[2,1,3]`

_Explanation source: [original post](https://leetcode.com/problems/swap-nodes-in-pairs/solutions/6073660/)_

```python
class Solution0024_SwapNodesInPairs_Approach1:
    def swapPairs(self, head: ListNode) -> ListNode:
        if not head or not head.next:
            return head

        dummy = ListNode(0)
        dummy.next = head
        prev = dummy

        while prev.next and prev.next.next:
            first = prev.next
            second = prev.next.next

            first.next = second.next
            second.next = first
            prev.next = second

            prev = first

        return dummy.next
```

### 🐍 Python 2: NeetCode Python — [`Solution0024_SwapNodesInPairs_Approach2.py`](./Solution0024_SwapNodesInPairs_Approach2.py)

```python
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution0024_SwapNodesInPairs_Approach2:
    def swapPairs(self, head: ListNode) -> ListNode:
        dummy = ListNode(0, head)
        prev, curr = dummy, head

        while curr and curr.next:
            # save ptrs
            nxtPair = curr.next.next
            second = curr.next

            # reverse this pair
            second.next = curr
            curr.next = nxtPair
            prev.next = second

            # update ptrs
            prev = curr
            curr = nxtPair

        return dummy.next
```
