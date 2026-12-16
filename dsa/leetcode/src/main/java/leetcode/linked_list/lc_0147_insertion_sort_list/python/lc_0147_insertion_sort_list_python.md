[← Back to Linked Lists](../../README.md)

# 🧩 #147 — Insertion Sort List (Python)

## 📖 Problem Statement

Given the `head` of a singly linked list, sort the list using **insertion sort** , and return _the sorted list's head_.

The steps of the **insertion sort** algorithm:

  1. Insertion sort iterates, consuming one input element each repetition and growing a sorted output list.
  2. At each iteration, insertion sort removes one element from the input data, finds the location it belongs within the sorted list and inserts it there.
  3. It repeats until no input elements remain.



The following is a graphical example of the insertion sort algorithm. The partially sorted list (black) initially contains only the first element in the list. One element (red) is removed from the input data and inserted in-place into the sorted list with each iteration.

![](../java/images/lc_0147_insertion_sort_list_img1.gif)

**Example 1:**

![](../java/images/lc_0147_insertion_sort_list_img2.jpg)
    
    
    **Input:** head = [4,2,1,3]
    **Output:** [1,2,3,4]
    

**Example 2:**

![](../java/images/lc_0147_insertion_sort_list_img3.jpg)
    
    
    **Input:** head = [-1,5,3,4,0]
    **Output:** [-1,0,3,4,5]
    

**Constraints:**

  * The number of nodes in the list is in the range `[1, 5000]`.
  * `-5000 <= Node.val <= 5000`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0147_InsertionSortList_Approach1_test.py`](../../../../../../test/python/linked_list/lc_0147_insertion_sort_list/Solution0147_InsertionSortList_Approach1_test.py) · [`Solution0147_InsertionSortList_Approach2_test.py`](../../../../../../test/python/linked_list/lc_0147_insertion_sort_list/Solution0147_InsertionSortList_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0147_InsertionSortList_Approach1.py`](./Solution0147_InsertionSortList_Approach1.py)

```python
class Solution0147_InsertionSortList_Approach1:
    def insertionSortList(self, head: ListNode) -> ListNode:
        dummy = ListNode()
        curr = head

        while curr:
            # At each iteration, we insert an element into the resulting list.
            prev = dummy

            # find the position to insert the current node
            while prev.next and prev.next.val <= curr.val:
                prev = prev.next

            next = curr.next
            # insert the current node to the new list
            curr.next = prev.next
            prev.next = curr

            # moving on to the next iteration
            curr = next

        return dummy.next
```

### 🐍 Python 2: NeetCode Python — [`Solution0147_InsertionSortList_Approach2.py`](./Solution0147_InsertionSortList_Approach2.py)

```python
class Solution0147_InsertionSortList_Approach2:
    def insertionSortList(self, head: Optional[ListNode]) -> Optional[ListNode]:
        if not head or not head.next:
            return head

        sentinel = ListNode()
        curr = head
        while curr:
            prev = sentinel
            while prev.next and curr.val >= prev.next.val:
                prev = prev.next

            curr.next, prev.next, curr = prev.next, curr, curr.next

        return sentinel.next
```
