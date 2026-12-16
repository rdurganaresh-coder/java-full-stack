[← Back to Linked Lists](../../README.md)

# 🧩 #1836 — Remove Duplicates From an Unsorted Linked List (Python)

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/remove-duplicates-from-an-unsorted-linked-list/)._

---

## 🐍 Python Solutions

**Python tests:** [`Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach1_test.py`](../../../../../../test/python/linked_list/lc_1836_remove_duplicates_from_an_unsorted_linked_list/Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach1_test.py) · [`Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach2_test.py`](../../../../../../test/python/linked_list/lc_1836_remove_duplicates_from_an_unsorted_linked_list/Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach1.py`](./Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach1.py)

```python
class Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach1:
    def deleteDuplicatesUnsorted(self, head: ListNode) -> ListNode:
        dummy = ListNode(-1, head)
        frequency = {}
        temp = head
        current = dummy.next
        prev = dummy

        # Count occurrences of each value in the linked list.
        while temp:
            if temp.val in frequency:
                frequency[temp.val] += 1
            else:
                frequency[temp.val] = 1
            temp = temp.next

        # Traverse the list and remove nodes with values that appear more than
        # once.
        while current:
            if frequency[current.val] > 1:
                # Delete current node from the list
                prev.next = current.next
            else:
                prev = current
            current = current.next
        return dummy.next
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach2.py`](./Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach2.py)

```python
class Solution1836_RemoveDuplicatesFromAnUnsortedLinkedList_Approach2:
    def deleteDuplicatesUnsorted(self, head: ListNode) -> ListNode:
        frequency = {}
        self.count_frequencies(head, frequency)
        return self.delete_duplicates_unsorted_helper(head, frequency)

    # Count the frequency of each value in the list
    def count_frequencies(self, head: ListNode, frequency: dict):
        current = head
        while current is not None:
            frequency[current.val] = frequency.get(current.val, 0) + 1
            current = current.next

    # Recursively delete duplicates based on the frequency map
    def delete_duplicates_unsorted_helper(
        self, head: ListNode, frequency: dict
    ) -> ListNode:
        if head is None:
            return None

        # Recursive call for the next node
        updated_next_node = self.delete_duplicates_unsorted_helper(
            head.next, frequency
        )
        head.next = updated_next_node

        # If the current node is a duplicate, return the updated next node
        if frequency[head.val] > 1:
            return updated_next_node

        # Otherwise, return the current node
        return head
```
