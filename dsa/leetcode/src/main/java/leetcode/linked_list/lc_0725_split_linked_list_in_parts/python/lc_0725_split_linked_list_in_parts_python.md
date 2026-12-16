[← Back to Linked Lists](../../README.md)

# 🧩 #725 — Split Linked List in Parts (Python)

## 📖 Problem Statement

Given the `head` of a singly linked list and an integer `k`, split the linked list into `k` consecutive linked list parts.

The length of each part should be as equal as possible: no two parts should have a size differing by more than one. This may lead to some parts being null.

The parts should be in the order of occurrence in the input list, and parts occurring earlier should always have a size greater than or equal to parts occurring later.

Return _an array of the_`k` _parts_.

**Example 1:**

![](../java/images/lc_0725_split_linked_list_in_parts_img1.jpg)
    
    
    **Input:** head = [1,2,3], k = 5
    **Output:** [[1],[2],[3],[],[]]
    **Explanation:**
    The first element output[0] has output[0].val = 1, output[0].next = null.
    The last element output[4] is null, but its string representation as a ListNode is [].
    

**Example 2:**

![](../java/images/lc_0725_split_linked_list_in_parts_img2.jpg)
    
    
    **Input:** head = [1,2,3,4,5,6,7,8,9,10], k = 3
    **Output:** [[1,2,3,4],[5,6,7],[8,9,10]]
    **Explanation:**
    The input has been split into consecutive parts with size difference at most 1, and earlier parts are a larger size than the later parts.
    

**Constraints:**

  * The number of nodes in the list is in the range `[0, 1000]`.
  * `0 <= Node.val <= 1000`
  * `1 <= k <= 50`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0725_SplitLinkedListInParts_Approach1_test.py`](../../../../../../test/python/linked_list/lc_0725_split_linked_list_in_parts/Solution0725_SplitLinkedListInParts_Approach1_test.py) · [`Solution0725_SplitLinkedListInParts_Approach2_test.py`](../../../../../../test/python/linked_list/lc_0725_split_linked_list_in_parts/Solution0725_SplitLinkedListInParts_Approach2_test.py) · [`Solution0725_SplitLinkedListInParts_Approach3_test.py`](../../../../../../test/python/linked_list/lc_0725_split_linked_list_in_parts/Solution0725_SplitLinkedListInParts_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0725_SplitLinkedListInParts_Approach1.py`](./Solution0725_SplitLinkedListInParts_Approach1.py)

```python
class Solution0725_SplitLinkedListInParts_Approach1:
    def splitListToParts(
        self, head: Optional[ListNode], k: int
    ) -> List[Optional[ListNode]]:
        ans = [None] * k

        size = 0
        current = head
        while current is not None:
            size += 1
            current = current.next

        split_size = size // k
        num_remaining_parts = size % k

        current = head
        for i in range(k):
            new_part = ListNode(0)
            tail = new_part

            current_size = split_size
            if num_remaining_parts > 0:
                num_remaining_parts -= 1
                current_size += 1
            for j in range(current_size):
                tail.next = ListNode(current.val)
                tail = tail.next
                current = current.next
            ans[i] = new_part.next

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0725_SplitLinkedListInParts_Approach2.py`](./Solution0725_SplitLinkedListInParts_Approach2.py)

```python
class Solution0725_SplitLinkedListInParts_Approach2:
    def splitListToParts(
        self, head: Optional[ListNode], k: int
    ) -> List[Optional[ListNode]]:
        ans = [None] * k

        # get total size of linked list
        size = 0
        current = head
        while current is not None:
            size += 1
            current = current.next

        # minimum size for the k parts
        split_size = size // k

        # Remaining nodes after splitting the k parts evenly.
        # These will be distributed to the first (size % k) nodes
        num_remaining_parts = size % k

        current = head
        prev = current
        for i in range(k):
            # create the i-th part
            new_part = current
            # calculate size of i-th part
            current_size = split_size
            if num_remaining_parts > 0:
                num_remaining_parts -= 1
                current_size += 1

            # traverse to end of new part
            j = 0
            while j < current_size:
                prev = current
                if current is not None:
                    current = current.next
                j += 1

            # cut off the rest of linked list
            if prev is not None:
                prev.next = None

            ans[i] = new_part

        return ans
```

### 🐍 Python 3: 【Video】Simple and Easy Solution  - Python, JavaScript, Java, C++ — [`Solution0725_SplitLinkedListInParts_Approach3.py`](./Solution0725_SplitLinkedListInParts_Approach3.py)

#### 📝 Explanation

**Intuition**

Calculate length of linked list and get length of each sub list.

---

**Solution Video**

**Please subscribe to my channel from here. I have 256 videos as of September 6th, 2023.**

**In the video, the steps of approach below are visualized using diagrams and drawings. I'm sure you understand the solution easily!**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

---

**Approach**

This is based on Python. Other might be different a bit.

1. **Calculate the length of the linked list**
   - Initialize a variable `length` to 0 to keep track of the number of nodes in the linked list.
   - Initialize a pointer `current` to the head of the linked list.
   - Use a `while` loop to traverse the linked list while updating `current` and incrementing `length` for each node in the list.

2. **Determine the size of each part**
   - Calculate `part_size` by dividing `length` by `k`. This gives you the base size of each part.
   - Calculate `larger_parts` by taking the remainder of `length` divided by `k`. This represents the number of parts that will have one extra element.

3. **Split the linked list into parts**
   - Initialize an empty list `result` to store the resulting linked list parts.
   - Reset the `current` pointer to the head of the linked list.
   - Use a `for` loop to iterate `k` times, where `k` is the number of parts to split the list into.
   - Calculate `sublist_size` based on whether the current part (`i`) should have an extra element. If `i` is less than `larger_parts`, add 1 to `part_size`; otherwise, use `part_size`.
   - If `sublist_size` is 0 (which can happen if `k` is greater than the length of the linked list), append `None` to the `result` list to represent an empty part.
   - Otherwise, create a `sublist_head` pointer to the current node, which will be the head of the sublist.
   - Use a nested `for` loop to traverse the sublist until you reach the end of the sublist (which is `sublist_size - 1` nodes). Update the `current` pointer accordingly.
   - Store the next node (`next_node`) after the sublist in `next_node`.
   - Set the `next` pointer of the current node to `None` to separate the sublist from the original list.
   - Append the `sublist_head` to the `result` list, representing one of the parts of the split linked list.
   - Update the `current` pointer to `next_node` to prepare for the next iteration.

4. **Return the result**
   - Return the `result` list, which contains the linked list split into parts.

This algorithm takes a linked list, calculates its length, determines the size of each part based on the desired number of parts, and then splits the linked list into those parts while maintaining the original order of elements.

**Complexity**

- Time complexity: O(n) or O(n + k)
Depends on size of n and k.

- Space complexity: O(k)

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/split-linked-list-in-parts/solutions/6280258/)_

```python
# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution0725_SplitLinkedListInParts_Approach3:
    def splitListToParts(self, head: Optional[ListNode], k: int) -> List[Optional[ListNode]]:
        # Step 1: Calculate the length of the linked list
        length = 0
        current = head
        while current:
            length += 1
            current = current.next

        # Step 2: Determine the size of each part
        part_size = length // k
        larger_parts = length % k

        # Initialize a list to store the results
        result = []

        # Step 3: Split the linked list into parts
        current = head
        for i in range(k):
            sublist_size = part_size + 1 if i < larger_parts else part_size
            if sublist_size == 0:
                result.append(None)
            else:
                sublist_head = current
                for _ in range(sublist_size - 1):
                    current = current.next
                next_node = current.next
                current.next = None
                result.append(sublist_head)
                current = next_node

        return result
```
