[← Back to Linked Lists](../../README.md)

# 🧩 #83 — Remove Duplicates from Sorted List (Python)

## 📖 Problem Statement

Given the `head` of a sorted linked list, _delete all duplicates such that each element appears only once_. Return _the linked list**sorted** as well_.

**Example 1:**

![](../java/images/lc_0083_remove_duplicates_from_sorted_list_img1.jpg)
    
    
    **Input:** head = [1,1,2]
    **Output:** [1,2]
    

**Example 2:**

![](../java/images/lc_0083_remove_duplicates_from_sorted_list_img2.jpg)
    
    
    **Input:** head = [1,1,2,3,3]
    **Output:** [1,2,3]
    

**Constraints:**

  * The number of nodes in the list is in the range `[0, 300]`.
  * `-100 <= Node.val <= 100`
  * The list is guaranteed to be **sorted** in ascending order.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0083_RemoveDuplicatesFromSortedList_Approach1_test.py`](../../../../../../test/python/linked_list/lc_0083_remove_duplicates_from_sorted_list/Solution0083_RemoveDuplicatesFromSortedList_Approach1_test.py) · [`Solution0083_RemoveDuplicatesFromSortedList_Approach2_test.py`](../../../../../../test/python/linked_list/lc_0083_remove_duplicates_from_sorted_list/Solution0083_RemoveDuplicatesFromSortedList_Approach2_test.py) · [`Solution0083_RemoveDuplicatesFromSortedList_Approach3_test.py`](../../../../../../test/python/linked_list/lc_0083_remove_duplicates_from_sorted_list/Solution0083_RemoveDuplicatesFromSortedList_Approach3_test.py)

### 🐍 Python 1: 【Video】Explain important points — [`Solution0083_RemoveDuplicatesFromSortedList_Approach1.py`](./Solution0083_RemoveDuplicatesFromSortedList_Approach1.py)

#### 📝 Explanation

**Intuition**

Remove next duplicate node.

---

**Solution Video Link**

**[⭐️ 83. Remove Duplicates from Sorted List](https://youtu.be/uyd5vc0TZmA)**

Thank you for your support!

---

**Approach**

Let's think about this example.

That is very simple. All we have to do is just to remove next duplicate node then connect current node with next next node.

---

⭐️ Points

Connect a current node with next next node when we found duplicate values.

One more important thing is that **we don't move head pointer to next when we found a duplicate value.**

Why?

Look at this example.

In this case we have a duplicate `1` and `1`, so remove `1`(= second `1`). Then move head pointer to next

We still have duplicate `1` and `1`. But it's hard to remove `1` because we are now at second `1`.

That's why it's good idea to stay at the same place when we found a duplicate value.

We found duplicate, so

---

Next difficulty is that **we want to return whole non duplicate list but head pointer is pointing at the last node.**

How can we deal with the problem?

My strategy is to copy head pointer to another variable. Let's say `res` before we iterate through the input list.

Let's see one by one.

Found a duplicate value at the next node. Remove it.

Next no duplicate (1 vs 2). Move head pointer to next.

Again found a duplicate value. Just remove it. We don't move the head pointer to next.

Next, `2 vs 3`. They are different, so move head pointer to next.

Then finish iteration. Now we have to return whole non duplicate list, luckily we have `res` pointing at the first node.

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Initialization**:

    - The function takes the `head` of a sorted linked list as input.
    - It initializes a variable `res` to keep track of the head of the modified list.

2. **Traverse the Linked List**:

    - The function uses a `while` loop to traverse the linked list.
    - The loop continues as long as `head` and `head.next` are not `None`.

3. **Check for Duplicates**:

    - Inside the loop, it checks if the current node's value (`head.val`) is equal to the next node's value (`head.next.val`).

4. **Remove Duplicates**:

    - If the values are equal, it means there is a duplicate.
    - The `next` pointer of the current node is updated to skip the next node and point to the node after the next (`head.next.next`).

5. **Move to the Next Node**:

    - If the values are not equal, the function moves the `head` pointer to the next node.

6. **Return the Result**:

    - After the loop completes, the function returns `res`, which points to the head of the modified linked list with duplicates removed.

---

Thank you for reading my post.

**⭐️ Subscribe URL**

_Explanation source: [original post](https://leetcode.com/problems/remove-duplicates-from-sorted-list/solutions/5810798/)_

```python
class Solution0083_RemoveDuplicatesFromSortedList_Approach1:
    def deleteDuplicates(self, head: Optional[ListNode]) -> Optional[ListNode]:
        res = head

        while head and head.next:
            if head.val == head.next.val:
                head.next = head.next.next
            else:
                head = head.next

        return res
```

### 🐍 Python 2: 100% Beats >> Beginner friendly >> Single loop used >> Easy code — [`Solution0083_RemoveDuplicatesFromSortedList_Approach2.py`](./Solution0083_RemoveDuplicatesFromSortedList_Approach2.py)

#### 📝 Explanation

**Intuition**

The key to this problem is that the linked list is sorted. Because of this, all nodes with duplicate values are grouped together    (e.g., 1 -> 1 -> 2, not 1 -> 2 -> 1).

To remove duplicates, we don't need a hash set or temporary buffer to remember values we've seen. We only need to look at the current node and its immediate neighbor. If they have the same value, the neighbor is a duplicate and can be removed.
**Approach**

The algorithm uses a single-pass linear traversal with a pointer (curr).

**Initialize**: Start a pointer curr at the head of the list.

**Traverse**: Loop through the list as long as curr and curr.next exist.

**Compare**: Check if the value of the current node (curr.val) is equal to the value of the next node (curr.next.val).

**IF EQUAL**
We skip the next node by changing the current node's pointer: curr.next = curr.next.next.

**Crucial Detail**: We do not move the curr pointer forward yet. We must stay on the current node to check if the new next node is also a duplicate (handling cases like 1 -> 1 -> 1).

**If Not Equal**:

**We simply move the pointer forward: curr = curr.next.**

Return: Once the loop finishes, return the original head.
**Complexity**

- Time complexity:
**O(N)**-We traverse the linked list exactly once. Each node is visited and processed in constant time.

- Space complexity:
**O(1)**-We only use a single pointer (curr) to track our position. We do not use any extra data structures (like arrays or hash sets) that grow with the input size.

_Explanation source: [original post](https://leetcode.com/problems/remove-duplicates-from-sorted-list/solutions/7548992/)_

```python
class Solution0083_RemoveDuplicatesFromSortedList_Approach2:
    def deleteDuplicates(self, head: Optional[ListNode]) -> Optional[ListNode]:
        curr=head
        while curr and curr.next:
            if curr.val==curr.next.val:
                curr.next=curr.next.next
            else:
                curr=curr.next
        return head
```

### 🐍 Python 3: NeetCode Python — [`Solution0083_RemoveDuplicatesFromSortedList_Approach3.py`](./Solution0083_RemoveDuplicatesFromSortedList_Approach3.py)

```python
class Solution0083_RemoveDuplicatesFromSortedList_Approach3:
    def deleteDuplicates(self, head: Optional[ListNode]) -> Optional[ListNode]:
        cur = head
        while cur:
            while cur.next and cur.next.val == cur.val:
                cur.next = cur.next.next
            cur = cur.next
        return head
```
