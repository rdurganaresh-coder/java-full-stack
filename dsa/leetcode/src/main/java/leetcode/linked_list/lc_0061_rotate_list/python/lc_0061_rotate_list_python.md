[← Back to Linked Lists](../../README.md)

# 🧩 #61 — Rotate List (Python)

## 📖 Problem Statement

Given the `head` of a linked list, rotate the list to the right by `k` places.

**Example 1:**

![](../java/images/lc_0061_rotate_list_img1.jpg)
    
    
    **Input:** head = [1,2,3,4,5], k = 2
    **Output:** [4,5,1,2,3]
    

**Example 2:**

![](../java/images/lc_0061_rotate_list_img2.jpg)
    
    
    **Input:** head = [0,1,2], k = 4
    **Output:** [2,0,1]
    

**Constraints:**

  * The number of nodes in the list is in the range `[0, 500]`.
  * `-100 <= Node.val <= 100`
  * `0 <= k <= 2 * 10^9`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0061_RotateList_Approach1_test.py`](../../../../../../test/python/linked_list/lc_0061_rotate_list/Solution0061_RotateList_Approach1_test.py) · [`Solution0061_RotateList_Approach2_test.py`](../../../../../../test/python/linked_list/lc_0061_rotate_list/Solution0061_RotateList_Approach2_test.py) · [`Solution0061_RotateList_Approach3_test.py`](../../../../../../test/python/linked_list/lc_0061_rotate_list/Solution0061_RotateList_Approach3_test.py)

### 🐍 Python 1: 【Video】Find new head — [`Solution0061_RotateList_Approach1.py`](./Solution0061_RotateList_Approach1.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

In this problem, we’re supposed to rotate a linked list to the right by k times. But rotating the list step by step and reconnecting nodes every time is kind of a pain, right? There's actually a simpler way to do it.

My idea is to figure out what the new head of the list will be after all the rotations, and then just rearrange the pointers once. That’s it.

Let’s say k = 2. That means we rotate the list to the right two times. So the new head will be the node that’s 2nd from the end. If k = 3, the new head will be the 3rd from the end, and so on.

There’s a really simple formula to find that spot:

But here’s the trick — in the actual code, we don’t want to stop at the new head. We want to stop right before it. Why? Because we need to cut the list there, and since it’s a singly linked list, we can’t go backward from the new head. We can only go forward.

So instead, we stop at:

and then break the link after that node.

Now, one problem: what if k is bigger than the length of the list? Like, what if k = 7 but the list only has 5 elements?

Then 5 - 7 - 1 = -3, which obviously doesn’t work.

But here’s the thing — rotating the list 5 times brings it back to where it started. So rotating it 7 times is the same as rotating it 2 times. (Because 7 % 5 = 2.)

So instead of just using k, we use:

That way, it doesn’t matter how big k is — it always gives us the right number of rotations.

And that's it. Once you figure out where the new head is supposed to be, the rest is just pointer rearranging.

In Python,

If you want to check visualization for linked list and pointers, please watch the video above!

---

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/rotate-list/solutions/6870528/)_

```python
class Solution0061_RotateList_Approach1:
    def rotateRight(self, head: Optional[ListNode], k: int) -> Optional[ListNode]:

        if not head:
            return head

        length = 1
        dummy = head

        while dummy.next:
            dummy = dummy.next
            length += 1

        position = k % length
        if position == 0:
            return head

        current = head

        for _ in range(length - position - 1):
            current = current.next

        new_head = current.next
        current.next = None
        dummy.next = head

        return new_head
```

### 🐍 Python 2: circular Linked List + Two Pointer traversal | Beats 100% | video solution available — [`Solution0061_RotateList_Approach2.py`](./Solution0061_RotateList_Approach2.py)

#### 📝 Explanation

**Intuition**

steps:
1. edge cases: 0 node or 1 node or k=0 (0 rotation) then return the original linked list
2. find the length of the list and the end node
3. reduce k using length as k = k%n where n is the length of the linked list
4. convert the linked list into a circular linked list
5. we have to shift k nodes, so the new head node will be (n-k)th node in 0-based indexing
6. so we take n-k-1 steps and then get our new head and new tail
7. return the new head

_Explanation source: [original post](https://leetcode.com/problems/rotate-list/solutions/8141595/)_

```python
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next

class Solution0061_RotateList_Approach2:
    def rotateRight(self, head: Optional[ListNode], k: int) -> Optional[ListNode]:
        if not head or not head.next or k == 0:
            return head

        # Step 1: find length and tail
        n = 1
        tail = head
        while tail.next:
            tail = tail.next
            n += 1

        # Step 2: reduce k
        k %= n
        if k == 0:
            return head

        # Step 3: make circular
        tail.next = head

        # Step 4: find new tail
        steps = n - k
        new_tail = head
        for _ in range(steps - 1):
            new_tail = new_tail.next

        # Step 5: break
        new_head = new_tail.next
        new_tail.next = None

        return new_head
```

### 🐍 Python 3: NeetCode Python — [`Solution0061_RotateList_Approach3.py`](./Solution0061_RotateList_Approach3.py)

```python
class Solution0061_RotateList_Approach3:
    def rotateRight(self, head: Optional[ListNode], k: int) -> Optional[ListNode]:
        if not head or not head.next or k == 0:
            return head

        old_head = head

        curr, size = head, 0
        while curr:
            curr, size = curr.next, size + 1

        if k % size == 0:
            return head

        k %= size
        slow = fast = head
        while fast and fast.next:
            if k <= 0:
                slow = slow.next
            fast = fast.next
            k -= 1

        new_tail, new_head, old_tail = slow, slow.next, fast
        new_tail.next, old_tail.next = None, old_head

        return new_head
```
