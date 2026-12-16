[← Back to Linked Lists](../../README.md)

# 🧩 #1019 — Next Greater Node In Linked List (Python)

## 📖 Problem Statement

You are given the `head` of a linked list with `n` nodes.

For each node in the list, find the value of the **next greater node**. That is, for each node, find the value of the first node that is next to it and has a **strictly larger** value than it.

Return an integer array `answer` where `answer[i]` is the value of the next greater node of the `i^th` node (**1-indexed**). If the `i^th` node does not have a next greater node, set `answer[i] = 0`.

**Example 1:**

![](../java/images/lc_1019_next_greater_node_in_linked_list_img1.jpg)
    
    
    **Input:** head = [2,1,5]
    **Output:** [5,5,0]
    

**Example 2:**

![](../java/images/lc_1019_next_greater_node_in_linked_list_img2.jpg)
    
    
    **Input:** head = [2,7,4,3,5]
    **Output:** [7,0,5,5,0]
    

**Constraints:**

  * The number of nodes in the list is `n`.
  * `1 <= n <= 10^4`
  * `1 <= Node.val <= 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1019_NextGreaterNodeInLinkedList_Approach1_test.py`](../../../../../../test/python/linked_list/lc_1019_next_greater_node_in_linked_list/Solution1019_NextGreaterNodeInLinkedList_Approach1_test.py) · [`Solution1019_NextGreaterNodeInLinkedList_Approach2_test.py`](../../../../../../test/python/linked_list/lc_1019_next_greater_node_in_linked_list/Solution1019_NextGreaterNodeInLinkedList_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1019_NextGreaterNodeInLinkedList_Approach1.py`](./Solution1019_NextGreaterNodeInLinkedList_Approach1.py)

```python
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution1019_NextGreaterNodeInLinkedList_Approach1:
    def nextLargerNodes(self, head: ListNode) -> List[int]:
        values = []
        while head:
            values.append(head.val)
            head = head.next

        answer = [0] * len(values)
        stack = []

        for i, value in enumerate(values):
            while stack and values[stack[-1]] < value:
                smaller = stack.pop()
                answer[smaller] = value
            stack.append(i)

        return answer
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1019_NextGreaterNodeInLinkedList_Approach2.py`](./Solution1019_NextGreaterNodeInLinkedList_Approach2.py)

```python
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution1019_NextGreaterNodeInLinkedList_Approach2:
    def nextLargerNodes(self, head: ListNode) -> List[int]:
        answer, stack = [], []
        # We use an integer 'cnt' to represent the index.
        cnt = 0

        while head:
        # Set the next greater value of the current value 'head.val' as 0 by default.
            answer.append(0)
            while stack and head.val > stack[-1][1]:
                curr_id, val = stack.pop()
                answer[curr_id] = head.val

            # Add both the index and the value to stack.
            stack.append([cnt, head.val])
            cnt += 1
            head = head.next

        return answer
```
