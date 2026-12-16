[← Back to Linked Lists](../../README.md)

# 🧩 #143 — Reorder List (Python)

## 📖 Problem Statement

You are given the head of a singly linked-list. The list can be represented as:
    
    
    L_0 → L_1 → … → L_n - 1 → L_n
    

_Reorder the list to be on the following form:_
    
    
    L_0 → L_n → L_1 → L_n - 1 → L_2 → L_n - 2 → …
    

You may not modify the values in the list's nodes. Only nodes themselves may be changed.

**Example 1:**

![](../java/images/lc_0143_reorder_list_img1.jpg)
    
    
    **Input:** head = [1,2,3,4]
    **Output:** [1,4,2,3]
    

**Example 2:**

![](../java/images/lc_0143_reorder_list_img2.jpg)
    
    
    **Input:** head = [1,2,3,4,5]
    **Output:** [1,5,2,4,3]
    

**Constraints:**

  * The number of nodes in the list is in the range `[1, 5 * 10^4]`.
  * `1 <= Node.val <= 1000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0143_ReorderList_Approach1_test.py`](../../../../../../test/python/linked_list/lc_0143_reorder_list/Solution0143_ReorderList_Approach1_test.py) · [`Solution0143_ReorderList_Approach2_test.py`](../../../../../../test/python/linked_list/lc_0143_reorder_list/Solution0143_ReorderList_Approach2_test.py) · [`Solution0143_ReorderList_Approach3_test.py`](../../../../../../test/python/linked_list/lc_0143_reorder_list/Solution0143_ReorderList_Approach3_test.py)

### 🐍 Python 1: 【Video】3 steps to solve the question — [`Solution0143_ReorderList_Approach1.py`](./Solution0143_ReorderList_Approach1.py)

#### 📝 Explanation

Reordering a linked list can be a challenging problem, but with the right approach, it becomes manageable. In this article, we’ll explain the theory behind solving this problem and provide a step-by-step explanation of the solution. We’ll also visualize the key steps for better understanding.

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Problem Statement**

Given the head of a singly linked list, reorder the list in the following manner:

- The first element is followed by the last element.
- The second element is followed by the second-to-last element.
- And so on.

For example:

- Input: `1 → 2 → 3 → 4 → 5`
- Output: `1 → 5 → 2 → 4 → 3`

**Constraints**

1. You must solve the problem in-place (i.e., without using extra memory for another list).
2. The algorithm should run efficiently.

---

**Approach and Theory**

The solution can be broken down into three key steps:

**Step 1: Splitting the List into Two Halves**

Using the **two-pointer technique**, we can identify the middle of the list:

- `slow` moves one step at a time.
- `fast` moves two steps at a time.

When `fast` reaches the end, `slow` will be at the midpoint of the list.

Example:

- Input: `1 → 2 → 3 → 4 → 5`
- After splitting: `1 → 2 → 3` and `4 → 5`

**Step 2: Reversing the Second Half**

Next, we reverse the second half of the list. Starting from the node after `slow`, we use a standard iterative reversal process to reverse the pointers.

Example:

- Before reversing: `4 → 5`
- After reversing: `5 → 4`

**Step 3: Merging the Two Halves**

Finally, we merge the two halves alternately:

- Take a node from the first half, then a node from the reversed second half.
- Repeat until all nodes are merged.

Example:

- First half: `1 → 2 → 3`
- Reversed second half: `5 → 4`
- Merged: `1 → 5 → 2 → 4 → 3`

---

**Visual Explanation**

**Initial List**

**Step 1: Splitting the List**

1. Initialize `slow` and `fast` to the head of the list.
2. Move `slow` one step and `fast` two steps at a time.

List is split:

---

**Step 2: Reversing the Second Half**

Using an iterative reversal process:

- Start with `node = null` and `second = 4 → 5`.

1. Reverse 4:

2. Reverse 5:

Reversed second half:

---

**Step 3: Merging the Two Halves**

1. Initialize:
   - `first = 1 → 2 → 3`
   - `second = 5 → 4`

2. Merge nodes alternately:

   - Take `1` from `first` and `5` from `second`:

   - Take `2` from `first` and `4` from `second`:

   - Take `3` from `first` (second is now null):

---

---

**Complete Code**

---

**Complexity Analysis**

1. **Time Complexity**: $$O(n)$$
   - Finding the middle takes $$O(n)$$.
   - Reversing the second half takes $$O(n/2)$$.
   - Merging the two halves takes $$O(n)$$.

2. **Space Complexity**: $$O(1)$$
   - The algorithm uses constant extra space as it modifies the list in-place.

---

**Conclusion**

By splitting the list, reversing the second half, and merging the halves, we can reorder the list efficiently in $$O(n)$$ time and $$O(1)$$ space. This approach demonstrates the power of combining basic techniques like the two-pointer method and iterative reversal to solve seemingly complex problems.

---

Thank you for reading my post.

**⭐️ Subscribe URL**

**⭐️ Related Video**

**206 Reverse Linked List**

_Explanation source: [original post](https://leetcode.com/problems/reorder-list/solutions/6750375/)_

```python
class Solution0143_ReorderList_Approach1:
    def reorderList(self, head: Optional[ListNode]) -> None:
        fast = head
        slow = head

        # Step 1: Find the middle of the list
        while fast and fast.next:
            fast = fast.next.next
            slow = slow.next

        # Step 2: Reverse the second half of the list
        second = slow.next
        slow.next = None
        node = None

        while second:
            temp = second.next
            second.next = node
            node = second
            second = temp

        # Step 3: Merge the two halves
        first = head
        second = node

        while second:
            temp1, temp2 = first.next, second.next
            first.next, second.next = second, temp1
            first, second = temp1, temp2
```

### 🐍 Python 2: 🚀 Best Optimal Solution | Easy Solution | Java | C++ | Python | JavaScript  — [`Solution0143_ReorderList_Approach2.py`](./Solution0143_ReorderList_Approach2.py)

#### 📝 Explanation

**🧠 Intuition**

We are given a linked list:

We need to reorder it as:

We are **not allowed to change node values**, only the links.

---

**Example**

After reordering:

---

**Another Example**

After reordering:

---

**⚙️ Approach**

The problem can be divided into **three simple steps**:

1️⃣ Find the middle of the linked list.

2️⃣ Reverse the second half.

3️⃣ Merge the two halves alternately.

---

**🔄 Step 1: Find the Middle**

**🔥 Key Idea**

Use Slow & Fast pointers.

When fast reaches the end,

---

**Example**

Split:

---

**🔄 Step 2: Reverse Second Half**

Reverse:

becomes

Now we have:

---

**🔄 Step 3: Merge Both Lists**

Now merge alternately.

Merge:

Done ✅

---

**📌 Step-by-Step Example**

**Find Middle**

---

**Reverse Second Half**

---

**Merge**

Final:

---

**⏱️ Complexity Analysis**

**Time Complexity**

- Find middle → O(n)
- Reverse second half → O(n)
- Merge lists → O(n)

Overall:

---

**Space Complexity**

Everything is done in-place.

---

**💻 Code**

---

**✅ Key Idea**

This gives an optimal **O(n) time and O(1) space solution**.

---

_Explanation source: [original post](https://leetcode.com/problems/reorder-list/solutions/8366743/)_

```python
class Solution0143_ReorderList_Approach2:
    def reorderList(self, head):

        if not head or not head.next:
            return

        # Step 1: Find Middle
        slow = head
        fast = head

        while fast.next and fast.next.next:
            slow = slow.next
            fast = fast.next.next

        # Step 2: Split List
        second = slow.next
        slow.next = None

        # Step 3: Reverse Second Half
        prev = None

        while second:
            nxt = second.next
            second.next = prev
            prev = second
            second = nxt

        second = prev

        # Step 4: Merge
        first = head

        while second:
            temp1 = first.next
            temp2 = second.next

            first.next = second
            second.next = temp1

            first = temp1
            second = temp2
```

### 🐍 Python 3: NeetCode Python — [`Solution0143_ReorderList_Approach3.py`](./Solution0143_ReorderList_Approach3.py)

```python
class Solution0143_ReorderList_Approach3:
    def reorderList(self, head: ListNode) -> None:
        # find middle
        slow, fast = head, head.next
        while fast and fast.next:
            slow = slow.next
            fast = fast.next.next

        # reverse second half
        second = slow.next
        prev = slow.next = None
        while second:
            tmp = second.next
            second.next = prev
            prev = second
            second = tmp

        # merge two halfs
        first, second = head, prev
        while second:
            tmp1, tmp2 = first.next, second.next
            first.next = second
            second.next = tmp1
            first, second = tmp1, tmp2
```
