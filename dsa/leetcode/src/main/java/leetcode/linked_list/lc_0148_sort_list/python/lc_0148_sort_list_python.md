[← Back to Linked Lists](../../README.md)

# 🧩 #148 — Sort List (Python)

## 📖 Problem Statement

Given the `head` of a linked list, return _the list after sorting it in**ascending order**_.

**Example 1:**

![](../java/images/lc_0148_sort_list_img1.jpg)
    
    
    **Input:** head = [4,2,1,3]
    **Output:** [1,2,3,4]
    

**Example 2:**

![](../java/images/lc_0148_sort_list_img2.jpg)
    
    
    **Input:** head = [-1,5,3,4,0]
    **Output:** [-1,0,3,4,5]
    

**Example 3:**
    
    
    **Input:** head = []
    **Output:** []
    

**Constraints:**

  * The number of nodes in the list is in the range `[0, 5 * 10^4]`.
  * `-10^5 <= Node.val <= 10^5`



**Follow up:** Can you sort the linked list in `O(n logn)` time and `O(1)` memory (i.e. constant space)?

---

## 🐍 Python Solutions

**Python tests:** [`Solution0148_SortList_test.py`](../../../../../../test/python/linked_list/lc_0148_sort_list/Solution0148_SortList_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0148_SortList.py`](./Solution0148_SortList.py)

```python
class Solution0148_SortList:
    def sortList(self, head: Optional[ListNode]) -> Optional[ListNode]:
        if not head or not head.next:
            return head

        mid = self.get_mid(head)
        left, right = self.sortList(head), self.sortList(mid)

        return self.merge_two_sorted(left, right)


    def merge_two_sorted(self, list1: Optional[ListNode], list2: Optional[ListNode]) -> Optional[ListNode]:
        if not list1:
            return list2

        if not list2:
            return list1

        sentinel = ListNode()
        prev = sentinel
        while list1 and list2:
            if list1.val < list2.val:
                prev.next = list1
                list1 = list1.next
            else:
                prev.next = list2
                list2 = list2.next
            prev = prev.next

        if list1:
            prev.next = list1
        else:
            prev.next = list2

        return sentinel.next


    def get_mid(self, head: Optional[ListNode]) -> Optional[ListNode]:
        mid_prev = None
        while head and head.next:
            mid_prev = mid_prev.next if mid_prev else head
            head = head.next.next

        mid = mid_prev.next
        mid_prev.next = None

        return mid
```
