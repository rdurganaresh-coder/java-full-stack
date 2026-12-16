[← Back to Linked Lists](../../README.md)

# 🧩 #206 — Reverse Linked List (Python)

## 📖 Problem Statement

Given the `head` of a singly linked list, reverse the list, and return _the reversed list_.

**Example 1:**

![](../java/images/lc_0206_reverse_linked_list_img1.jpg)
    
    
    **Input:** head = [1,2,3,4,5]
    **Output:** [5,4,3,2,1]
    

**Example 2:**

![](../java/images/lc_0206_reverse_linked_list_img2.jpg)
    
    
    **Input:** head = [1,2]
    **Output:** [2,1]
    

**Example 3:**
    
    
    **Input:** head = []
    **Output:** []
    

**Constraints:**

  * The number of nodes in the list is the range `[0, 5000]`.
  * `-5000 <= Node.val <= 5000`



**Follow up:** A linked list can be reversed either iteratively or recursively. Could you implement both?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0206_ReverseLinkedList_Approach1_test.py`](../../../../../../test/python/linked_list/lc_0206_reverse_linked_list/Solution0206_ReverseLinkedList_Approach1_test.py) · [`Solution0206_ReverseLinkedList_Approach2_test.py`](../../../../../../test/python/linked_list/lc_0206_reverse_linked_list/Solution0206_ReverseLinkedList_Approach2_test.py) · [`Solution0206_ReverseLinkedList_Approach3_test.py`](../../../../../../test/python/linked_list/lc_0206_reverse_linked_list/Solution0206_ReverseLinkedList_Approach3_test.py)

### 🐍 Python 1: 【Video】Solution with visualization — [`Solution0206_ReverseLinkedList_Approach1.py`](./Solution0206_ReverseLinkedList_Approach1.py)

#### 📝 Explanation

**Intuition**

I think the easiest way to understand linked list should be drawing.

---

**Solution Video**

**[⭐️ 206. Reverse Linked List video is available from here](https://youtu.be/9TsQmdRAxT8)**

**You can understand my solution with visualization and I have more +450 videos for technical interviews. Check it out!!**

Thank you for your support!

---

**Approach**

I think this is classic algorithm to reverse linked list, so you can use the same idea to other linked list problem.

First of all, we create a new node, let's say `node` initalized with `null`. In the end, this is a return value.

Let's see how it works.

First of all, we keep `head.next`. I'll explain why soon.

Next, in the end, we can return `3 → 2 → 1 → null`, so `1` will be the last node and next node of `1` should be `null`.

That's why we update `head.next` with `node` we initialized at first, so that we can disconnect the link between `node 1` and `node 2` and connect between `node 1` and `null`.

Next, we want node `1` for next node of node `2`, so update `node` we initalized with current `head`

At last, we want to update `head` but problem is **there is no connection between node 1 and node 2 right now.**

That's why `node` we initliazed at fist comes into play. Actually we have `node 2` with `temp`. Just update `head` with `temp`, so that we can move `head` to the next node(= `node 2`), even if we don't have connection between `node 1` and `node 2`.

Those are whole process to reverse linked list.

---

⭐️ Points

Step 1, keep `next node` of `head` with `temp`
Step 2, update `head.next` with `node` we initialized
Step 3, update `node` we initialized with `head`
Step 4, update `head` with `temp`

---

I'll speed up.

Step 1

Step 2

Step 3

Step 4

Again, Step 1

Step 2

Step 3

Step 4

Now, `head` is `null`, so we stop iteration. Look at `n` which is initliazed by us. `n` is now `node 3` and `node 3` should be the first node in reversed linked list.

All we have to do is just

From the node we return, linked list is should be `3 → 2 → 1 → null`. Looks good!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by step Algorithm**

1. **Initialization**:
   - We start by initializing a variable `node` to `None`. This variable will eventually become the new head of the reversed linked list.

2. **Traversal and Reversal**:
   - We enter a `while` loop where we iterate through each node of the original linked list, starting from the head (`head`).

   - Within the loop, we first store the next node of the current node (`head`) in a temporary variable `temp`. This is crucial because we will be modifying the `next` pointer of the current node, which will otherwise result in losing access to the next node.

   - Then, we update the `next` pointer of the current node (`head`) to point to the `node`, effectively reversing the direction of the pointer.

   - After updating the `next` pointer of the current node, we move the `node` pointer to the current node. This essentially builds the reversed linked list incrementally.

   - Finally, we move the `head` pointer to the next node (`temp`), effectively advancing to the next node in the original linked list.

3. **Termination**:
   - We continue this process until we have traversed the entire original linked list (`head` becomes `None`), at which point we exit the `while` loop.

4. **Return**:
   - We return the `node` pointer, which now points to the new head of the reversed linked list.

---

**Solution 2 - Recursive Solution**

I didn't realize there was a follow-up question when I solved this question, so here's the code for the recursive solution:

---

Thank you for reading my post.

**⭐️ Subscribe URL**

---

**[⭐️ "141. Linked List Cycle" video is available from here](https://youtu.be/cBs5ko1ye4Q)**

_Explanation source: [original post](https://leetcode.com/problems/reverse-linked-list/solutions/6072712/)_

```python
class Solution0206_ReverseLinkedList_Approach1:
    def reverseList(self, head: Optional[ListNode]) -> Optional[ListNode]:
        node = None

        while head:
            temp = head.next
            head.next = node
            node = head
            head = temp

        return node
```

### 🐍 Python 2: Step By Step Explained with Images. Easiest to understand. Java, C++, Python, JavaScript, Go Codes — [`Solution0206_ReverseLinkedList_Approach2.py`](./Solution0206_ReverseLinkedList_Approach2.py)

#### 📝 Explanation

**Intuition**

This is a basic linked list reversal algorithm. Can be used in various other problems so just understand this one and memorize it.

**Approach**

**Complexity**

- Time complexity:
The time complexity of this solution is $$O(n)$$, because we reversed the linked list in a single pass, where 𝑛 n is the number of nodes in a linked list.

- Space complexity:
The space complexity of this solution is $$O(1)$$, because no extra memory is used.

**Algorithm / Pseudo Code**

**Commented Java Code**

**Un-Commented Java Code**

**Recursive Solution**

**A single upvote is all it takes :)**

---------------------------------------------------------------------

_Explanation source: [original post](https://leetcode.com/problems/reverse-linked-list/solutions/5612752/)_

```python
class Solution0206_ReverseLinkedList_Approach2:
    def reverseList(self, head: ListNode) -> ListNode:
        # Initialize pointers
        prev = None  # Previous node starts as None
        curr = head  # Current node starts at the head

        # Traverse the list
        while curr is not None:
            next_node = curr.next  # Save the next node

            curr.next = prev  # Reverse the link

            # Move pointers forward
            prev = curr  # Move prev to the current node
            curr = next_node  # Move curr to the next node

        # prev is now the new head of the reversed list
        return prev
```

### 🐍 Python 3: 🌟Best Solution Ever! 🚀 Python|| Java|| C++|| C|| JavaScript|| Go|| C#....... 💻🌟 — [`Solution0206_ReverseLinkedList_Approach3.py`](./Solution0206_ReverseLinkedList_Approach3.py)

#### 📝 Explanation

**🌀 Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Reversing a linked list involves flipping the direction of the links between the nodes. Instead of having each node point to the next node, we reverse the pointers so that each node points to the previous node.

---

**🛠️ Approach**

<!-- Describe your approach to solving the problem. -->
1. Start with two pointers:
   - `prev` initialized to `None` (the new end of the reversed list).
   - `curr` initialized to `head` (the node currently being processed).

2. Traverse the list while:
   - Saving the next node (`next_node`).
   - Reversing the `next` pointer of the current node (`curr.next = prev`).
   - Advancing both `prev` and `curr` to the next nodes.

3. Once the traversal is complete, `prev` will point to the new head of the reversed list.

---

**⏱️ Complexity**

- **Time complexity:**
  $$O(n)$$ — We traverse each node once.

- **Space complexity:**
  $$O(1)$$ — We reverse the list in place using constant extra space.

---

**🌟 **Visual Explanation of the Algorithm**

**Problem: Reverse a Singly Linked List**

We want to transform:

Into:

---

**Initialization**

We start with:
- `prev = None`
- `curr = head` (points to `1 -> 2 -> 3 -> 4 -> 5 -> None`).

**Initial state:**

---

**Step-by-Step Reversal**

**Step 1: Process the first node**

1. Save `next_node = curr.next` (points to `2 -> 3 -> 4 -> 5 -> None`).
2. Reverse the link: `curr.next = prev` (`1 -> None`).
3. Move the pointers forward:
   - `prev = curr` (now points to `1 -> None`).
   - `curr = next_node` (now points to `2 -> 3 -> 4 -> 5 -> None`).

**State after step 1:**

---

**Step 2: Process the second node**

1. Save `next_node = curr.next` (points to `3 -> 4 -> 5 -> None`).
2. Reverse the link: `curr.next = prev` (`2 -> 1 -> None`).
3. Move the pointers forward:
   - `prev = curr` (now points to `2 -> 1 -> None`).
   - `curr = next_node` (now points to `3 -> 4 -> 5 -> None`).

**State after step 2:**

---

**Step 3: Process the third node**

1. Save `next_node = curr.next` (points to `4 -> 5 -> None`).
2. Reverse the link: `curr.next = prev` (`3 -> 2 -> 1 -> None`).
3. Move the pointers forward:
   - `prev = curr` (now points to `3 -> 2 -> 1 -> None`).
   - `curr = next_node` (now points to `4 -> 5 -> None`).

**State after step 3:**

---

**Step 4: Process the fourth node**

1. Save `next_node = curr.next` (points to `5 -> None`).
2. Reverse the link: `curr.next = prev` (`4 -> 3 -> 2 -> 1 -> None`).
3. Move the pointers forward:
   - `prev = curr` (now points to `4 -> 3 -> 2 -> 1 -> None`).
   - `curr = next_node` (now points to `5 -> None`).

**State after step 4:**

---

**Step 5: Process the fifth node**

1. Save `next_node = curr.next` (points to `None`).
2. Reverse the link: `curr.next = prev` (`5 -> 4 -> 3 -> 2 -> 1 -> None`).
3. Move the pointers forward:
   - `prev = curr` (now points to `5 -> 4 -> 3 -> 2 -> 1 -> None`).
   - `curr = next_node` (now points to `None`).

**State after step 5:**

---

**Termination**

When `curr` becomes `None`, the traversal ends. At this point:
- `prev` points to the new head of the reversed list:

Return `prev` as the new head of the reversed list.

---

**🎯 **Final Illustration of Reversal**

**Before**

**After**

---

**Key Takeaways**

1. The algorithm uses **three pointers** (`prev`, `curr`, `next_node`) to traverse and reverse the list.
2. Each node's `next` pointer is reversed in-place, resulting in an $$O(1)$$ space complexity.
3. The process stops when all nodes are traversed, and `prev` holds the new head.

---

**🚀 Code**

**Python 🐍**

---

**Java ☕**

---

**C++ 💻**

---

**JavaScript 🖥️**

---

**Go 🦫**

---

**C 🌟**

---

**C# 💻**

---

**Kotlin 🚀**

---

**TypeScript 🌐**

---

**Swift 🍎**

---

---

**🌈 Visual Explanation**

**Input**

**Step-by-Step Reversal**

1. **Initial State:**
   - `prev = None`
   - `curr = 1 -> 2 -> 3 -> 4 -> None`

2. **Iteration 1:**
   - Save `next_node = 2 -> 3 -> 4 -> None`
   - Reverse: `1 -> None`
   - Move pointers: `prev = 1`, `curr = 2 -> 3 -> 4 -> None`

3. **Iteration 2:**
   - Save `next_node = 3 -> 4 -> None`
   - Reverse: `2 -> 1 -> None`
   - Move pointers: `prev = 2`, `curr = 3 -> 4 -> None`

4. **Iteration 3:**
   - Save `next_node = 4 -> None`
   - Reverse: `3 -> 2 -> 1 -> None`
   - Move pointers: `prev = 3`, `curr = 4 -> None`

5. **Iteration 4:**
   - Save `next_node = None`
   - Reverse: `4 -> 3 -> 2 -> 1 -> None`
   - Move pointers: `prev = 4`, `curr = None`

**Output**

Now, `prev` points to the new head of the reversed list. 🎉
To make the explanation of the algorithm perfectly visible and easy to understand, I'll break it down into **visual diagrams** that mimic the process step-by-step.

**Key Takeaways**

1. The algorithm uses **three pointers** (`prev`, `curr`, `next_node`) to traverse and reverse the list.
2. Each node's `next` pointer is reversed in-place, resulting in an $$O(1)$$ space complexity.
3. The process stops when all nodes are traversed, and `prev` holds the new head.

_Explanation source: [original post](https://leetcode.com/problems/reverse-linked-list/solutions/6240777/)_

```python
# Definition for singly-linked list.
class ListNode:
    def __init__(self, val=0, next=None):
        self.val = val
        self.next = next

class Solution0206_ReverseLinkedList_Approach3:
    def reverseList(self, head: Optional[ListNode]) -> Optional[ListNode]:
        prev = None
        curr = head
        while curr is not None:
            next_node = curr.next  # Save next node
            curr.next = prev  # Reverse the pointer
            prev = curr  # Move prev forward
            curr = next_node  # Move curr forward
        return prev
```
