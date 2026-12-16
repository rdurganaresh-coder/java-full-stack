[← Back to Linked Lists](../../README.md)

# 🧩 #21 — Merge Two Sorted Lists (Python)

## 📖 Problem Statement

You are given the heads of two sorted linked lists `list1` and `list2`.

Merge the two lists into one **sorted** list. The merged list must contain all the original nodes, with their links rearranged so that the values are in non-decreasing order.

Return _the head of the merged linked list_.

**Example 1:**

![](../java/images/lc_0021_merge_two_sorted_lists_img1.jpg)
    
    
    **Input:** list1 = [1,2,4], list2 = [1,3,4]
    **Output:** [1,1,2,3,4,4]
    

**Example 2:**
    
    
    **Input:** list1 = [], list2 = []
    **Output:** []
    

**Example 3:**
    
    
    **Input:** list1 = [], list2 = [0]
    **Output:** [0]
    

**Constraints:**

  * The number of nodes in both lists is in the range `[0, 50]`.
  * `-100 <= Node.val <= 100`
  * Both `list1` and `list2` are sorted in **non-decreasing** order.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0021_MergeTwoSortedLists_Approach1_test.py`](../../../../../../test/python/linked_list/lc_0021_merge_two_sorted_lists/Solution0021_MergeTwoSortedLists_Approach1_test.py) · [`Solution0021_MergeTwoSortedLists_Approach2_test.py`](../../../../../../test/python/linked_list/lc_0021_merge_two_sorted_lists/Solution0021_MergeTwoSortedLists_Approach2_test.py) · [`Solution0021_MergeTwoSortedLists_Approach3_test.py`](../../../../../../test/python/linked_list/lc_0021_merge_two_sorted_lists/Solution0021_MergeTwoSortedLists_Approach3_test.py)

### 🐍 Python 1: 【Video】Using dummy pointer and recursion solution as a bonus — [`Solution0021_MergeTwoSortedLists_Approach1.py`](./Solution0021_MergeTwoSortedLists_Approach1.py)

#### 📝 Explanation

**Intuition**

Using dummpy pointer

---

**Solution Video Link**

**[⭐️ 21. Merge Two Sorted Lists video is available from here](https://youtu.be/eaRfv5VY7sI)**

**You can understand my solution with visialization and I have more +450 videos for technical interviews. Check it out!!**

Thank you for your support!

---

**Approach**

Just compare two values from `list 1` and `list 2`, then take the small value and create a new list.

But problem is that we can't return "the head of the merged linked list". So my strategy is to use dummy pointer which is always pointing to head node as a next node.

I visualized the solution in the video. Please check it out!

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

**Complexity**

- Time complexity: $$O(m + n)$$
`m` is length of `list1` and `n` is length of `list2`

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

1. **Initialize variables:**
    - We create a dummy node to serve as the starting point of the merged list.
    - We initialize a pointer `cur` to keep track of the current node in the merged list, initially pointing to the dummy node.

2. **Merge the lists:**
    - We iterate through both lists until either `list1` or `list2` becomes None.
    - At each iteration, we compare the values of the current nodes of `list1` and `list2`.
    - If the value of the current node in `list1` is greater than that of `list2`, we append the current node of `list2` to the merged list and move `list2` pointer to the next node.
    - Otherwise, we append the current node of `list1` to the merged list and move `list1` pointer to the next node.

3. **Append remaining nodes:**
    - After the loop, if there are remaining nodes in either `list1` or `list2`, we append them to the end of the merged list.

4. **Return the merged list:**
    - We return the next node after the dummy node, which is the head of the merged list.

This algorithm effectively merges two sorted lists into one sorted list by splicing together their nodes.

---

**Bonus**

These are bonus codes with recursion.

---

**⭐️ Subscribe URL**

---

**Next Question**

**[⭐️ 26. Remove Duplicates from Sorted Array](https://youtu.be/_uwQgr5GlTM)**

**[](https://youtu.be/_uwQgr5GlTM)**

_Explanation source: [original post](https://leetcode.com/problems/merge-two-sorted-lists/solutions/6048156/)_

```python
class Solution0021_MergeTwoSortedLists_Approach1:
    def mergeTwoLists(self, list1: Optional[ListNode], list2: Optional[ListNode]) -> Optional[ListNode]:
        dummy = ListNode()
        cur = dummy

        while list1 and list2:
            if list1.val > list2.val:
                cur.next = list2
                list2 = list2.next
            else:
                cur.next = list1
                list1 = list1.next

            cur = cur.next

        if list1:
            cur.next = list1
        else:
            cur.next = list2

        return dummy.next
```

### 🐍 Python 2: (VIDEO) Step-by-Step Visualization and Explanation — [`Solution0021_MergeTwoSortedLists_Approach2.py`](./Solution0021_MergeTwoSortedLists_Approach2.py)

#### 📝 Explanation

</a>

We'll create a starting node called `head` and use a pointer called `current` to traverse the two lists.  At each iteration of the loop, we compare the values of the nodes at list1 and list2, and point `current.next` to the <i>smaller</i> node.  Then we advance the pointers and repeat until one of the list pointers reaches the end of the list.

At this point, there's no need to iterate through the rest of the other list because we know that it's still in sorted order.  So `current.next = list1 or list2` points current.next to the list that still has nodes left.  The last step is just to return `head.next`, since head was just a placeholder node and the actual list starts at `head.next`.

_Explanation source: [original post](https://leetcode.com/problems/merge-two-sorted-lists/solutions/3627101/)_

```python
# Definition for singly-linked list.
# class ListNode(object):
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution0021_MergeTwoSortedLists_Approach2(object):
    def mergeTwoLists(self, list1, list2):
        head = ListNode()
        current = head
        while list1 and list2:
            if list1.val < list2.val:
                current.next = list1
                list1 = list1.next
            else:
                current.next = list2
                list2 = list2.next
            current = current.next

        current.next = list1 or list2
        return head.next
```

### 🐍 Python 3: Simple approach | All language codes🔥| Beats 100% 💯  — [`Solution0021_MergeTwoSortedLists_Approach3.py`](./Solution0021_MergeTwoSortedLists_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Think of merging two sorted lists like merging two sorted arrays. The idea is to always take the smallest element available from both lists and add it to the result.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Create a dummy node: This helps in handling the head node smoothly without extra conditions.
1. Use two pointers (curr1 and curr2) to traverse both linked lists (list1 and list2).
1. Compare the values at the current nodes of both lists:
    - Attach the node with the smaller value to the new list.
    - Move the pointer of the list from which the node was taken forward.
    - Move the temp pointer forward to maintain the merged list.
4. After the loop ends, one list might still have remaining nodes:
    - Attach the non-empty list directly to the merged list.
5. Return dummyNode->next, as dummyNode itself is just a placeholder.

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/merge-two-sorted-lists/solutions/6507849/)_

```python
class ListNode:
    def __init__(self, val=0, next=None):
        self.val = val
        self.next = next

class Solution0021_MergeTwoSortedLists_Approach3:
    def mergeTwoLists(self, list1: ListNode, list2: ListNode) -> ListNode:
        dummyNode = ListNode(-1)
        temp = dummyNode

        curr1, curr2 = list1, list2

        while curr1 and curr2:
            if curr1.val < curr2.val:
                temp.next = curr1
                curr1 = curr1.next
            else:
                temp.next = curr2
                curr2 = curr2.next
            temp = temp.next

        # Attach the remaining nodes
        temp.next = curr1 if curr1 else curr2

        return dummyNode.next
```
