[← Back to Linked Lists](../../README.md)

# 🧩 #82 — Remove Duplicates from Sorted List II (Python)

## 📖 Problem Statement

You are given the `head` of a **sorted** linked list.

Delete all nodes that have **duplicate** numbers, leaving only **distinct** numbers from the original list.

Return the linked list **sorted** as well.

**Example 1:**

![](../java/images/lc_0082_remove_duplicates_from_sorted_list_ii_img1.jpg)
    
    
    **Input:** head = [1,2,3,3,4,4,5]
    **Output:** [1,2,5]
    

**Example 2:**

![](../java/images/lc_0082_remove_duplicates_from_sorted_list_ii_img2.jpg)
    
    
    **Input:** head = [1,1,1,2,3]
    **Output:** [2,3]
    

**Constraints:**

  * The number of nodes in the list is in the range `[0, 300]`.
  * `-100 <= Node.val <= 100`
  * The list is guaranteed to be **sorted** in ascending order.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0082_RemoveDuplicatesFromSortedListIi_Approach1_test.py`](../../../../../../test/python/linked_list/lc_0082_remove_duplicates_from_sorted_list_ii/Solution0082_RemoveDuplicatesFromSortedListIi_Approach1_test.py) · [`Solution0082_RemoveDuplicatesFromSortedListIi_Approach2_test.py`](../../../../../../test/python/linked_list/lc_0082_remove_duplicates_from_sorted_list_ii/Solution0082_RemoveDuplicatesFromSortedListIi_Approach2_test.py) · [`Solution0082_RemoveDuplicatesFromSortedListIi_Approach3_test.py`](../../../../../../test/python/linked_list/lc_0082_remove_duplicates_from_sorted_list_ii/Solution0082_RemoveDuplicatesFromSortedListIi_Approach3_test.py)

### 🐍 Python 1: [Beats 100% 🔥] | Easiest Explanation for Beginners 🚀 | Java, Python, C++, JavaScript — [`Solution0082_RemoveDuplicatesFromSortedListIi_Approach1.py`](./Solution0082_RemoveDuplicatesFromSortedListIi_Approach1.py)

#### 📝 Explanation

**💡 Intuition**

We want to **remove all duplicate nodes entirely** from a sorted linked list, keeping only nodes that appear exactly once. A dummy node helps us handle edge cases where duplicates occur at the start.

---

**🧠 Approach**

* Use a dummy node pointing to the head.
* Traverse the list using two pointers: `prev` (last confirmed unique node) and `cur` (current node being inspected).
* If `cur.val == cur.next.val`, skip all nodes with the same value.
* Otherwise, move `prev` forward.
* Return the list starting from `dummy.next`.

---

**⏱️ Complexity**

* **Time complexity:** $O(n)$
* **Space complexity:** $O(1)$

---

_Explanation source: [original post](https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/solutions/6801800/)_

```python
class Solution0082_RemoveDuplicatesFromSortedListIi_Approach1:
    def deleteDuplicates(self, head: Optional[ListNode]) -> Optional[ListNode]:
        dummy = ListNode(-1)
        dummy.next = head
        prev = dummy
        cur = head

        while cur and cur.next:
            if cur.val == cur.next.val:
                while cur.next and cur.val == cur.next.val:
                    cur = cur.next
                prev.next = cur.next  # Skip all duplicates
            else:
                prev = prev.next  # Move to next distinct node
            cur = cur.next

        return dummy.next
```

### 🐍 Python 2: simple solution — [`Solution0082_RemoveDuplicatesFromSortedListIi_Approach2.py`](./Solution0082_RemoveDuplicatesFromSortedListIi_Approach2.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We have to return the linked list which are not even repeated once.
the nodes which are repeated must be deleted.

**Approach**

<!-- Describe your approach to solving the problem. -->
SO our approach is quite simple we would be maintaining a prev node which is actually pointing before the head node.
This is because sometimes we could have the first node as the duplicate node so we maintain it.
Then we check from the initial one and check that if it is identical with the next node adjacent to it, if it is not then we simply point it to that node which means we are considering that into our final list.
If we found a identical one wih adjacent then untill we get the same number repeated we keep on moving the pointer to the node where the vaue is not equal to the previous one. In this way we remove the duplicates.
At last when we remove we link the dummy node to i as the next one making it ready for checking the next nodes.
This is our main logic:-

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/solutions/7002012/)_

```python
class Solution0082_RemoveDuplicatesFromSortedListIi_Approach2:
    def deleteDuplicates(self, head: Optional[ListNode]) -> Optional[ListNode]:
        if not head or not head.next:
            return head

        dummy = ListNode(-1)  # Dummy node to handle edge cases
        prev = dummy
        prev.next = head
        curr = head

        while curr and curr.next:
            if curr.val == curr.next.val:
                # Skip all duplicates
                while curr.next and curr.val == curr.next.val:
                    curr = curr.next
                prev.next = curr.next  # Skip duplicates
            else:
                prev = prev.next  # Move prev forward if no duplicates
            curr = curr.next  # Move curr forward

        return dummy.next
```

### 🐍 Python 3: 🧹 LeetCode 82: Remove Duplicates from Sorted List II (Brute → Optimal) | Cpp | Java | Python — [`Solution0082_RemoveDuplicatesFromSortedListIi_Approach3.py`](./Solution0082_RemoveDuplicatesFromSortedListIi_Approach3.py)

#### 📝 Explanation

**📂 Problem Statement**

Given the head of a **sorted** linked list, delete all nodes that have duplicate numbers, leaving only distinct numbers from the original list. Return the linked list sorted as well.

---

**🖊️ Examples**

**Example 1**

**Example 2**

---

**✅ Constraints**

* `0 <= Nodes in list <= 300`
* `-100 <= Node.val <= 100`
* List is **sorted in ascending order**

---

**💡 Brute Force Approach**

**💭 Idea**

* Traverse the list and **count frequency** of each value using a hashmap.
* Traverse again and **build a new list** with values that appeared **only once**.

**⏲️ Time and Space Complexity**

* **Time:** O(n)
* **Space:** O(n)

---

**⚡ Optimal Approach (In-place)**

**💭 Idea**

* Use a dummy node and **pointers** to skip duplicates in one pass.
* If `current.val == current.next.val`, skip all such nodes.

**⏲️ Time and Space Complexity**

* **Time:** O(n)
* **Space:** O(1)
---

_Explanation source: [original post](https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/solutions/6737975/)_

```python
class Solution0082_RemoveDuplicatesFromSortedListIi_Approach3:
    def deleteDuplicates(self, head: Optional[ListNode]) -> Optional[ListNode]:
        freq = {}
        curr = head
        while curr:
            freq[curr.val] = freq.get(curr.val, 0) + 1
            curr = curr.next

        dummy = ListNode(0)
        tail = dummy
        curr = head
        while curr:
            if freq[curr.val] == 1:
                tail.next = ListNode(curr.val)
                tail = tail.next
            curr = curr.next
        return dummy.next
```
