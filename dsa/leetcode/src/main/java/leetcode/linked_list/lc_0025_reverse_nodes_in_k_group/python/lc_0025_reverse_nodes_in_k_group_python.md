[← Back to Linked Lists](../../README.md)

# 🧩 #25 — Reverse Nodes in k-Group (Python)

## 📖 Problem Statement

Given the `head` of a linked list, reverse the nodes of the list `k` at a time, and return _the modified list_.

`k` is a positive integer and is less than or equal to the length of the linked list. If the number of nodes is not a multiple of `k` then left-out nodes, in the end, should remain as it is.

You may not alter the values in the list's nodes, only nodes themselves may be changed.

**Example 1:**

![](../java/images/lc_0025_reverse_nodes_in_k_group_img1.jpg)
    
    
    **Input:** head = [1,2,3,4,5], k = 2
    **Output:** [2,1,4,3,5]
    

**Example 2:**

![](../java/images/lc_0025_reverse_nodes_in_k_group_img2.jpg)
    
    
    **Input:** head = [1,2,3,4,5], k = 3
    **Output:** [3,2,1,4,5]
    

**Constraints:**

  * The number of nodes in the list is `n`.
  * `1 <= k <= n <= 5000`
  * `0 <= Node.val <= 1000`



**Follow-up:** Can you solve the problem in `O(1)` extra memory space?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0025_ReverseNodesInKGroup_Approach1_test.py`](../../../../../../test/python/linked_list/lc_0025_reverse_nodes_in_k_group/Solution0025_ReverseNodesInKGroup_Approach1_test.py) · [`Solution0025_ReverseNodesInKGroup_Approach2_test.py`](../../../../../../test/python/linked_list/lc_0025_reverse_nodes_in_k_group/Solution0025_ReverseNodesInKGroup_Approach2_test.py) · [`Solution0025_ReverseNodesInKGroup_Approach3_test.py`](../../../../../../test/python/linked_list/lc_0025_reverse_nodes_in_k_group/Solution0025_ReverseNodesInKGroup_Approach3_test.py)

### 🐍 Python 1: 【Video】Recursive pattern + Bonus coding with iterative pattern — [`Solution0025_ReverseNodesInKGroup_Approach1.py`](./Solution0025_ReverseNodesInKGroup_Approach1.py)

#### 📝 Explanation

**Intuition**

**Solution Video**

**[⭐️ Reverse Nodes in K-Group video is available from here](https://youtu.be/q6FrF7TLMJM)**

Thank you for your support!

---

**Approach**

This problem is actually not that difficult. We need to reverse every k nodes each time. So, what we need to realize here is that we need to know the node that is k steps ahead from the current node each time. The nodes from the current node up to the node right before the k-th node ahead will be the target nodes for this reversal.

For example,

The first target nodes we should reverse are 1 and 2.

---

If you don't know how to reverse linked list, check this video. This is an algorithm you should know for linked list problems.

**[⭐️ 206. Reverse Linked List video is available from here](https://youtu.be/9TsQmdRAxT8)**

---

After we reverse 1 and 2

Then head next(= head.next) should be reversed next k-group which are 3 and 4. In Python

Next head should be tail.

After reverse 3 and 4.

Then next "head.next" should be tail which is 5 only. But in this case one node is not enough to create k-group. That's why we return 5 itself and connect it after node 3.

Then we return 4 → 3 → 5 and connect them after 1. In the end

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n / k)$$ or $$O(n)$$
    - The algorithm is recursive: each recursive call processes k nodes. There will be approximately `n / k` recursive calls on the call stack at the deepest point.
    - This is `O(n)` in the worst case (when k = 1), but in practice often better.

**Bonus Coding**

This is iterative pattern. Time is O(n) but space is O(1). I hope you understand this if you understand the first solution.

---

Thank you for reading my post.

**Other LinkedList question video**

**[⭐️ Palindrome Linked List video is available from here](https://youtu.be/X6VjvRSC0-E)**

_Explanation source: [original post](https://leetcode.com/problems/reverse-nodes-in-k-group/solutions/6896538/)_

```python
class Solution0025_ReverseNodesInKGroup_Approach1:
    def reverseKGroup(self, head: Optional[ListNode], k: int) -> Optional[ListNode]:
        if not head:
            return None

        tail = head

        for _ in range(k):
            if not tail:
                return head
            tail = tail.next

        def reverse(cur, end):
            prev = None

            while cur != end:
                next = cur.next
                cur.next = prev
                prev = cur
                cur = next

            return prev      

        new_head = reverse(head, tail)
        head.next = self.reverseKGroup(tail, k)

        return new_head
```

### 🐍 Python 2: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0025_ReverseNodesInKGroup_Approach2.py`](./Solution0025_ReverseNodesInKGroup_Approach2.py)

#### 📝 Explanation

**Intuition**

1. Reverse a segment of \( k \) nodes at a time:
   - This can be done iteratively by adjusting the `next` pointers within each group.
2. Handle edge cases:
   - If there are fewer than \( k \) nodes remaining, skip reversing for that segment.
3. Ensure the list is correctly reconnected after each segment is reversed.

---

**Algorithm**

**Steps**

1. **Initialize Pointers**:
   - Use a dummy node to simplify the process of modifying the head.
   - Use `prev` to track the node before the current segment and `curr` to point to the head of the current segment.

2. **Count Nodes**:
   - Traverse the list to count the total number of nodes.

3. **Iteratively Reverse \( k \)-Node Groups**:
   - While there are at least \( k \) nodes remaining:
     1. Identify the next \( k \)-node segment.
     2. Reverse the segment iteratively by adjusting `next` pointers.
     3. Reconnect the reversed segment with the rest of the list.
     4. Move `prev` and `curr` to the next segment.

4. **Handle Remaining Nodes**:
   - If fewer than \( k \) nodes are left, keep them as is.

5. **Return the New Head**:
   - The new head of the list is `dummy->next`.

---

**Complexity**

- **Time Complexity**: \( O(n) \)
  - Each node is processed at most twice: once for counting and once for reversing.
- **Space Complexity**: \( O(1) \)
  - The solution uses only pointers and does not require additional space.

---

**Implementation** Bru**

**C++**

---

**Java**

---

**Python 3**

---

**Examples**

**Example 1**

- **Input**: `head = [1,2,3,4,5], k = 2`
- **Process**:
  - Reverse `[1,2]` → `[2,1]`
  - Reverse `[3,4]` → `[4,3]`
  - Remaining `[5]` remains unchanged.
- **Output**: `[2,1,4,3,5]`

**Example 2**

- **Input**: `head = [1,2,3,4,5], k = 3`
- **Process**:
  - Reverse `[1,2,3]` → `[3,2,1]`
  - Remaining `[4,5]` remains unchanged.
- **Output**: `[3,2,1,4,5]`

_Explanation source: [original post](https://leetcode.com/problems/reverse-nodes-in-k-group/solutions/6073691/)_

```python
class Solution0025_ReverseNodesInKGroup_Approach2:
    def reverseKGroup(self, head: ListNode, k: int) -> ListNode:
        if not head or k == 1:
            return head

        dummy = ListNode(0)
        dummy.next = head
        prev = dummy
        curr = head

        # Count the number of nodes in the list
        count = 0
        while curr:
            count += 1
            curr = curr.next

        # Reverse k nodes at a time
        while count >= k:
            curr = prev.next
            nxt = curr.next

            # Reverse k nodes
            for _ in range(1, k):
                curr.next = nxt.next
                nxt.next = prev.next
                prev.next = nxt
                nxt = curr.next

            prev = curr
            count -= k

        return dummy.next
```

### 🐍 Python 3: Best Solution for Arrays 🚀 in C++, Python and Java || 100% working — [`Solution0025_ReverseNodesInKGroup_Approach3.py`](./Solution0025_ReverseNodesInKGroup_Approach3.py)

#### 📝 Explanation

**Intuition**

🚀 The problem is about reversing nodes in chunks of `k` while maintaining the order of leftover nodes. First, think of reversing a small part of the list, then recursively handle the rest.

**Approach**

1️⃣ Count if there are at least `k` nodes.
2️⃣ Reverse the first `k` nodes.
3️⃣ Recursively call for the rest and connect.

**Complexity**

- Time complexity: $$O(n)$$
- Space complexity: $$O(n/k)$$ (recursion stack)

**Connect with me on LinkedIn for more insights! 🌟 Link in bio**

_Explanation source: [original post](https://leetcode.com/problems/reverse-nodes-in-k-group/solutions/6402897/)_

```python
class Solution0025_ReverseNodesInKGroup_Approach3:
    def reverse(self, start, end):
        prev, curr = None, start
        while curr != end:
            nxt = curr.next
            curr.next = prev
            prev = curr
            curr = nxt
        return prev

    def reverseKGroup(self, head, k):
        count, temp = 0, head
        while temp and count < k:
            temp = temp.next
            count += 1
        if count < k:
            return head

        new_head = self.reverse(head, temp)
        head.next = self.reverseKGroup(temp, k)
        return new_head
```
