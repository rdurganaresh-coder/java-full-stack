[← Back to Linked Lists](../../README.md)

# 🧩 #92 — Reverse Linked List II (Python)

## 📖 Problem Statement

Given the `head` of a singly linked list and two integers `left` and `right` where `left <= right`, reverse the nodes of the list from position `left` to position `right`, and return _the reversed list_.

**Example 1:**

![](../java/images/lc_0092_reverse_linked_list_ii_img1.jpg)
    
    
    **Input:** head = [1,2,3,4,5], left = 2, right = 4
    **Output:** [1,4,3,2,5]
    

**Example 2:**
    
    
    **Input:** head = [5], left = 1, right = 1
    **Output:** [5]
    

**Constraints:**

  * The number of nodes in the list is `n`.
  * `1 <= n <= 500`
  * `-500 <= Node.val <= 500`
  * `1 <= left <= right <= n`



**Follow up:** Could you do it in one pass?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0092_ReverseLinkedListIi_Approach1_test.py`](../../../../../../test/python/linked_list/lc_0092_reverse_linked_list_ii/Solution0092_ReverseLinkedListIi_Approach1_test.py) · [`Solution0092_ReverseLinkedListIi_Approach2_test.py`](../../../../../../test/python/linked_list/lc_0092_reverse_linked_list_ii/Solution0092_ReverseLinkedListIi_Approach2_test.py)

### 🐍 Python 1: 【Video】Simple Solution — [`Solution0092_ReverseLinkedListIi_Approach1.py`](./Solution0092_ReverseLinkedListIi_Approach1.py)

#### 📝 Explanation

If you didn't solve this question, I suggest that you should solve this question first. This is a related question of Reverse Linked List Ⅱ but much easier.

**[⭐️ Reverse Linked List video is available from here](https://youtu.be/9TsQmdRAxT8)**

---

**Solution Video**

**In the video, the steps of approach below are visualized using diagrams and drawings. I'm sure you understand the solution easily!**

**[⭐️ Reverse Linked List Ⅱ video is available from here](https://youtu.be/vE__gU1MUnw)**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

This is based on Python. Other might be different a bit.

1. Check for base cases.
   - If the linked list is empty (`not head`) or `left` is equal to `right`, return the original `head` as there is no reversal needed.

2. Initialize a `dummy` node to simplify edge cases and connect it to the head of the linked list.
   - Create a `dummy` node with a value of 0 and set its `next` pointer to the `head` of the linked list. This dummy node helps in handling the case when `left` is 1.

3. Traverse the list to find the (left-1)-th node.
   - Initialize a `prev` pointer to `dummy`.
   - Loop `left - 1` times to move the `prev` pointer to the node just before the left-th node.

4. Reverse the portion of the linked list from the left-th node to the right-th node.
   - Initialize a `cur` pointer to `prev.next`.
   - Loop `right - left` times to reverse the direction of the pointers in this portion of the linked list:
     - Store the next node (`temp`) of `cur` to avoid losing the reference.
     - Update the `cur.next` to point to `temp.next`, effectively reversing the direction.
     - Move `temp.next` to point to `prev.next`, effectively moving `temp` to the correct position in the reversed portion.
     - Update `prev.next` to point to `temp`, making `temp` the new next node of `prev`.

5. Return the new head of the modified linked list.
   - `dummy.next` points to the head of the modified linked list, so return `dummy.next` as the result.

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/reverse-linked-list-ii/solutions/5418381/)_

```python
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution0092_ReverseLinkedListIi_Approach1:
    def reverseBetween(self, head: Optional[ListNode], left: int, right: int) -> Optional[ListNode]:

        if not head or left == right:
            return head

        dummy = ListNode(0, head)
        prev = dummy

        for _ in range(left - 1):
            prev = prev.next

        cur = prev.next
        for _ in range(right - left):
            temp = cur.next
            cur.next = temp.next
            temp.next = prev.next
            prev.next = temp

        return dummy.next
```

### 🐍 Python 2: NeetCode Python — [`Solution0092_ReverseLinkedListIi_Approach2.py`](./Solution0092_ReverseLinkedListIi_Approach2.py)

```python
class Solution0092_ReverseLinkedListIi_Approach2:
    def reverseBetween(
        self, head: Optional[ListNode], left: int, right: int
    ) -> Optional[ListNode]:
        dummy = ListNode(0, head)

        # 1) reach node at position "left"
        leftPrev, cur = dummy, head
        for i in range(left - 1):
            leftPrev, cur = cur, cur.next

        # Now cur="left", leftPrev="node before left"
        # 2) reverse from left to right
        prev = None
        for i in range(right - left + 1):
            tmpNext = cur.next
            cur.next = prev
            prev, cur = cur, tmpNext

        # 3) Update pointers
        leftPrev.next.next = cur  # cur is node after "right"
        leftPrev.next = prev  # prev is "right"
        return dummy.next
```
