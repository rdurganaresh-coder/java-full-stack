[← Back to Linked Lists](../../README.md)

# 🧩 #876 — Middle of the Linked List (Python)

## 📖 Problem Statement

Given the `head` of a singly linked list, return _the middle node of the linked list_.

If there are two middle nodes, return **the second middle** node.

**Example 1:**

![](../java/images/lc_0876_middle_of_the_linked_list_img1.jpg)
    
    
    **Input:** head = [1,2,3,4,5]
    **Output:** [3,4,5]
    **Explanation:** The middle node of the list is node 3.
    

**Example 2:**

![](../java/images/lc_0876_middle_of_the_linked_list_img2.jpg)
    
    
    **Input:** head = [1,2,3,4,5,6]
    **Output:** [4,5,6]
    **Explanation:** Since the list has two middle nodes with values 3 and 4, we return the second one.
    

**Constraints:**

  * The number of nodes in the list is in the range `[1, 100]`.
  * `1 <= Node.val <= 100`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0876_MiddleOfTheLinkedList_Approach1_test.py`](../../../../../../test/python/linked_list/lc_0876_middle_of_the_linked_list/Solution0876_MiddleOfTheLinkedList_Approach1_test.py) · [`Solution0876_MiddleOfTheLinkedList_Approach2_test.py`](../../../../../../test/python/linked_list/lc_0876_middle_of_the_linked_list/Solution0876_MiddleOfTheLinkedList_Approach2_test.py)

### 🐍 Python 1: simple solution for beginners — [`Solution0876_MiddleOfTheLinkedList_Approach1.py`](./Solution0876_MiddleOfTheLinkedList_Approach1.py)

#### 📝 Explanation

**Intuition**

So we have to return the middle of the linked list.
<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->
So the approach is simple, as we are having the linked list even when we return a single node we get the complete next list so we traverse until the middle of the list and return that node.

Here we cannot traverse back in a linear linked list as we only have the next address field but not the previous one.
We will be having two pointers, one as fast and the other as slow.
the fast pointer when reaches to the end of the list the slow pointer should be at the middle.

This could be possible when we start the fast pointer with the double of the slow.
That is when slow is at i pos the fast will be at 2i.

Which will be when fast pointer reaches at n, which is the last node then the slow pointer would be at the half of n which is n/2 and so called middle node of the list and we return that slow pointer which makes the complete left list to be returned.

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/middle-of-the-linked-list/solutions/6994595/)_

```python
class Solution0876_MiddleOfTheLinkedList_Approach1:
    def middleNode(self, head: Optional[ListNode]) -> Optional[ListNode]:
        slow = head
        fast = head

        while fast and fast.next:
            slow = slow.next
            fast = fast.next.next

        return slow
```

### 🐍 Python 2: NeetCode Python — [`Solution0876_MiddleOfTheLinkedList_Approach2.py`](./Solution0876_MiddleOfTheLinkedList_Approach2.py)

```python
class Solution0876_MiddleOfTheLinkedList_Approach2:
    def middleNode(self, head: Optional[ListNode]) -> Optional[ListNode]:
        if not head or not head.next:
            return head

        slow = fast = head
        while fast and fast.next:
            slow, fast = slow.next, fast.next.next

        return slow
```
