[← Back to Linked Lists](../../README.md)

# 🧩 #1669 — Merge In Between Linked Lists (Python)

## 📖 Problem Statement

You are given two linked lists: `list1` and `list2` of sizes `n` and `m` respectively.

Remove `list1`'s nodes from the `a^th` node to the `b^th` node, and put `list2` in their place.

The blue edges and nodes in the following figure indicate the result:

![](../java/images/lc_1669_merge_in_between_linked_lists_img1.png)

_Build the result list and return its head._

**Example 1:**

![](../java/images/lc_1669_merge_in_between_linked_lists_img2.png)
    
    
    **Input:** list1 = [10,1,13,6,9,5], a = 3, b = 4, list2 = [1000000,1000001,1000002]
    **Output:** [10,1,13,1000000,1000001,1000002,5]
    **Explanation:** We remove the nodes 3 and 4 and put the entire list2 in their place. The blue edges and nodes in the above figure indicate the result.
    

**Example 2:**

![](../java/images/lc_1669_merge_in_between_linked_lists_img3.png)
    
    
    **Input:** list1 = [0,1,2,3,4,5,6], a = 2, b = 5, list2 = [1000000,1000001,1000002,1000003,1000004]
    **Output:** [0,1,1000000,1000001,1000002,1000003,1000004,6]
    **Explanation:** The blue edges and nodes in the above figure indicate the result.
    

**Constraints:**

  * `3 <= list1.length <= 10^4`
  * `1 <= a <= b < list1.length - 1`
  * `1 <= list2.length <= 10^4`

---

## 🐍 Python Solutions

**Python tests:** [`Solution1669_MergeInBetweenLinkedLists_Approach1_test.py`](../../../../../../test/python/linked_list/lc_1669_merge_in_between_linked_lists/Solution1669_MergeInBetweenLinkedLists_Approach1_test.py) · [`Solution1669_MergeInBetweenLinkedLists_Approach2_test.py`](../../../../../../test/python/linked_list/lc_1669_merge_in_between_linked_lists/Solution1669_MergeInBetweenLinkedLists_Approach2_test.py) · [`Solution1669_MergeInBetweenLinkedLists_Approach3_test.py`](../../../../../../test/python/linked_list/lc_1669_merge_in_between_linked_lists/Solution1669_MergeInBetweenLinkedLists_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1669_MergeInBetweenLinkedLists_Approach1.py`](./Solution1669_MergeInBetweenLinkedLists_Approach1.py)

```python
class Solution1669_MergeInBetweenLinkedLists_Approach1:
    def mergeInBetween(self, list1: ListNode, a: int, b: int, list2: ListNode) -> ListNode:
        merge_array = []

        # Add list1 node values before `a` to the array.
        index = 0
        current1 = list1
        while index < a:
            merge_array.append(current1.val)
            current1 = current1.next
            index += 1

        # Add list2 node values to the array
        current2 = list2
        while current2 is not None:
            merge_array.append(current2.val)
            current2 = current2.next

        # Find node b + 1
        while index < b + 1:
            current1 = current1.next
            index += 1

        # Add list1 node values after `b` to the array.
        while current1 is not None:
            merge_array.append(current1.val)
            current1 = current1.next

        # Build a linked list with the result by iterating over the array
        # in reverse order and inserting new nodes to the front of the list
        result_list = None
        for i in range(len(merge_array)):
            new_node = ListNode(merge_array.pop(), result_list)
            result_list = new_node
        return result_list
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1669_MergeInBetweenLinkedLists_Approach2.py`](./Solution1669_MergeInBetweenLinkedLists_Approach2.py)

```python
class Solution1669_MergeInBetweenLinkedLists_Approach2:
    def mergeInBetween(self, list1: ListNode, a: int, b: int, list2: ListNode) -> ListNode:
        start = ListNode()
        end = list1

        # Set start to node a - 1 and end to node b
        for index in range (b):
            if index == a - 1:
                start = end
            end = end.next

        # Connect the start node to list2
        start.next = list2

        # Find the tail of list2
        while (list2.next is not None):
            list2 = list2.next
        # Set the tail of list2 to end.next
        list2.next = end.next
        end.next = None

        return list1
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1669_MergeInBetweenLinkedLists_Approach3.py`](./Solution1669_MergeInBetweenLinkedLists_Approach3.py)

```python
class Solution1669_MergeInBetweenLinkedLists_Approach3:
    def mergeInBetween(self, list1: ListNode, a: int, b: int, list2: ListNode) -> ListNode:
        def find_tail(current: ListNode) -> ListNode:
            if current.next is None:
                return current
            return find_tail(current.next)

        def merge(index, start, end):
            # Set start to node a - 1
            if index == a - 1:
                start = end 

            # Base case
            if index == b:
                # Connect the start node to list2
                start.next = list2
                # Set the tail of list2 to end.next
                tail_of_list2 = find_tail(list2)
                tail_of_list2.next = end.next
                end.next = None
                return list1

            return merge(index + 1, start, end.next)

        # Return the merge function with 
        # index = 0, start = none, and end = list1
        return merge(0, None, list1)
```
