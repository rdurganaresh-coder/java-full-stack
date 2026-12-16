[← Back to Linked Lists](../../README.md)

# 🧩 #141 — Linked List Cycle (Python)

## 📖 Problem Statement

Given `head`, the head of a linked list, determine if the linked list has a cycle in it.

There is a cycle in a linked list if there is some node in the list that can be reached again by continuously following the `next` pointer. Internally, `pos` is used to denote the index of the node that tail's `next` pointer is connected to. **Note that`pos` is not passed as a parameter**.

Return `true` _if there is a cycle in the linked list_. Otherwise, return `false`.

**Example 1:**

![](../java/images/lc_0141_linked_list_cycle_img1.png)
    
    
    **Input:** head = [3,2,0,-4], pos = 1
    **Output:** true
    **Explanation:** There is a cycle in the linked list, where the tail connects to the 1st node (0-indexed).
    

**Example 2:**

![](../java/images/lc_0141_linked_list_cycle_img2.png)
    
    
    **Input:** head = [1,2], pos = 0
    **Output:** true
    **Explanation:** There is a cycle in the linked list, where the tail connects to the 0th node.
    

**Example 3:**

![](../java/images/lc_0141_linked_list_cycle_img3.png)
    
    
    **Input:** head = [1], pos = -1
    **Output:** false
    **Explanation:** There is no cycle in the linked list.
    

**Constraints:**

  * The number of the nodes in the list is in the range `[0, 10^4]`.
  * `-10^5 <= Node.val <= 10^5`
  * `pos` is `-1` or a **valid index** in the linked-list.



**Follow up:** Can you solve it using `O(1)` (i.e. constant) memory?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0141_LinkedListCycle_Approach1_test.py`](../../../../../../test/python/linked_list/lc_0141_linked_list_cycle/Solution0141_LinkedListCycle_Approach1_test.py) · [`Solution0141_LinkedListCycle_Approach2_test.py`](../../../../../../test/python/linked_list/lc_0141_linked_list_cycle/Solution0141_LinkedListCycle_Approach2_test.py)

### 🐍 Python 1: 【Video】Using two pointers — [`Solution0141_LinkedListCycle_Approach1.py`](./Solution0141_LinkedListCycle_Approach1.py)

#### 📝 Explanation

**Intuition**

The main idea to solve the question of detecting a cycle in a singly-linked list is to use the concept of two pointers: a "slow" pointer that moves one step at a time and a "fast" pointer that moves two steps at a time. By having these two pointers traverse the list simultaneously, if there is a cycle, the fast pointer will eventually catch up to the slow pointer. If there is no cycle, the fast pointer will reach the end of the list.

---

**Solution Video Link**

**[⭐️ "141. Linked List Cycle" video is available from here](https://youtu.be/cBs5ko1ye4Q)**

**In the video, the steps of approach below are visualized using diagrams and drawings. I'm sure you understand the solution easily!**

---

**Approach**

This is based on Python. Other might be different a bit.

1. Initialize `fast` and `slow` pointers to the head of the linked list.
   - `fast` and `slow` are initially pointing to the head of the linked list, which is the starting point.

2. Enter a loop while both `fast` and `fast.next` are not null.
   - This loop will continue until either `fast` or `fast.next` becomes null, indicating the end of the linked list or if there is no cycle.

3. Move the `fast` pointer two steps ahead (`fast = fast.next.next`) and the `slow` pointer one step ahead (`slow = slow.next`).
   - This step simulates the two-pointer traversal where `fast` moves twice as fast as `slow`.

4. Check if `fast` is equal to `slow`.
   - If `fast` and `slow` pointers meet at the same node, it means there is a cycle in the linked list, and we return `True`.

5. If the loop exits without finding a cycle, return `False`.
   - If the loop completes without finding a cycle, it means that the `fast` pointer has reached the end of the list, and there is no cycle. In this case, we return `False`.

This algorithm uses two pointers, `fast` and `slow`, to traverse the linked list. The `fast` pointer moves twice as fast as the `slow` pointer. If there is a cycle, the `fast` pointer will eventually catch up to the `slow` pointer. If there is no cycle, the `fast` pointer will reach the end of the list, and the function will return `False`. This algorithm is an efficient way to detect cycles in a singly-linked list.

---

◽️ Related Video

---

**Complexity**

- Time complexity: O(n)

- Space complexity: O(1)

---

Thank you for reading my post.

**⭐️ Subscribe URL**

---

**Next Question**

**[⭐️ "268. Missing Number" video is available from here](https://youtu.be/jVn0ZPzfAGk)**

_Explanation source: [original post](https://leetcode.com/problems/linked-list-cycle/solutions/6086375/)_

```python
class Solution0141_LinkedListCycle_Approach1:
    def hasCycle(self, head: Optional[ListNode]) -> bool:

        fast = head
        slow = head

        while fast and fast.next:
            fast = fast.next.next
            slow = slow.next

            if fast == slow:
                return True

        return False
```

### 🐍 Python 2: NeetCode Python — [`Solution0141_LinkedListCycle_Approach2.py`](./Solution0141_LinkedListCycle_Approach2.py)

```python
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, x):
#         self.val = x
#         self.next = None


class Solution0141_LinkedListCycle_Approach2:
    def hasCycle(self, head: ListNode) -> bool:
        slow, fast = head, head

        while fast and fast.next:
            slow = slow.next
            fast = fast.next.next
            if slow == fast:
                return True
        return False
```
