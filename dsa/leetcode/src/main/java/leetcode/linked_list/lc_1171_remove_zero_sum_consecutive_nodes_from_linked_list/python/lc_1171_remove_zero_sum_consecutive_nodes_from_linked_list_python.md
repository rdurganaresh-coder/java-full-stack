[← Back to Linked Lists](../../README.md)

# 🧩 #1171 — Remove Zero Sum Consecutive Nodes from Linked List (Python)

## 📖 Problem Statement

Given the `head` of a linked list, we repeatedly delete consecutive sequences of nodes that sum to `0` until there are no such sequences.

After doing so, return the head of the final linked list. You may return any such answer.

(Note that in the examples below, all sequences are serializations of `ListNode` objects.)

**Example 1:**
    
    
    **Input:** head = [1,2,-3,3,1]
    **Output:** [3,1]
    **Note:** The answer [1,2,1] would also be accepted.
    

**Example 2:**
    
    
    **Input:** head = [1,2,3,-3,4]
    **Output:** [1,2,4]
    

**Example 3:**
    
    
    **Input:** head = [1,2,3,-3,-2]
    **Output:** [1]
    

**Constraints:**

  * The given linked list will contain between `1` and `1000` nodes.
  * Each node in the linked list has `-1000 <= node.val <= 1000`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach1_test.py`](../../../../../../test/python/linked_list/lc_1171_remove_zero_sum_consecutive_nodes_from_linked_list/Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach1_test.py) · [`Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach2_test.py`](../../../../../../test/python/linked_list/lc_1171_remove_zero_sum_consecutive_nodes_from_linked_list/Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach2_test.py) · [`Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach3_test.py`](../../../../../../test/python/linked_list/lc_1171_remove_zero_sum_consecutive_nodes_from_linked_list/Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach1.py`](./Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach1.py)

```python
class Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach1:
    def removeZeroSumSublists(self, head: Optional[ListNode]) -> Optional[ListNode]:
        front = ListNode(0, head)
        start = front

        while start is not None:
            prefix_sum = 0
            end = start.next

            while end is not None:
                # Add end's value to the prefix sum
                prefix_sum += end.val
                # Delete zero sum consecutive sequence 
                # by setting node before sequence to node after
                if prefix_sum == 0:
                    start.next = end.next
                end = end.next

            start = start.next

        return front.next
```

### 🐍 Python 2: Official Editorial #2 — [`Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach2.py`](./Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach2.py)

```python
class Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach2:
    def removeZeroSumSublists(self, head: Optional[ListNode]) -> Optional[ListNode]:
        front = ListNode(0, head)
        current = front
        prefix_sum = 0
        prefix_sum_to_node = {0: front}

        # Calculate the prefix sum for each node and add to the hashmap
        # Duplicate prefix sum values will be replaced
        while current is not None:
            prefix_sum += current.val
            prefix_sum_to_node[prefix_sum] = current
            current = current.next

        # Reset prefix sum and current
        prefix_sum = 0
        current = front

        # Delete zero sum consecutive sequences 
        # by setting node before sequence to node after
        while current is not None:
            prefix_sum += current.val
            current.next = prefix_sum_to_node[prefix_sum].next
            current = current.next

        return front.next
```

### 🐍 Python 3: Official Editorial #3 — [`Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach3.py`](./Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach3.py)

```python
class Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach3:
    def removeZeroSumSublists(self, head: Optional[ListNode]) -> Optional[ListNode]:
        front = ListNode(0, head)
        current = front
        prefix_sum = 0
        prefix_sum_to_node = {}
        while current is not None:
            # Add current's value to the prefix sum
            prefix_sum += current.val

            # If prefix_sum is already in the hashmap,
            # we have found a zero-sum sequence:
            if prefix_sum in prefix_sum_to_node:
                prev = prefix_sum_to_node[prefix_sum]
                current = prev.next

                # Delete zero sum nodes from hashmap
                # to prevent incorrect deletions from linked list
                p = prefix_sum + current.val
                while p != prefix_sum:
                    del prefix_sum_to_node[p]
                    current = current.next
                    p += current.val

                # Make connection from the node before 
                # the zero sum sequence to the node after
                prev.next = current.next
            else:
                # Add new prefix_sum to hashmap
                prefix_sum_to_node[prefix_sum] = current

            # Progress to next element in list
            current = current.next

        return front.next
```
