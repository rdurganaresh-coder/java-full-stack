[← Back to Linked Lists](../../README.md)

# 🧩 #2487 — Remove Nodes From Linked List (Python)

## 📖 Problem Statement

You are given the `head` of a linked list.

Remove every node which has a node with a greater value anywhere to the right side of it.

Return _the_`head` _of the modified linked list._

**Example 1:**

![](../java/images/lc_2487_remove_nodes_from_linked_list_img1.png)
    
    
    **Input:** head = [5,2,13,3,8]
    **Output:** [13,8]
    **Explanation:** The nodes that should be removed are 5, 2 and 3.
    - Node 13 is to the right of node 5.
    - Node 13 is to the right of node 2.
    - Node 8 is to the right of node 3.
    

**Example 2:**
    
    
    **Input:** head = [1,1,1,1]
    **Output:** [1,1,1,1]
    **Explanation:** Every node has value 1, so no nodes are removed.
    

**Constraints:**

  * The number of the nodes in the given list is in the range `[1, 10^5]`.
  * `1 <= Node.val <= 10^5`

---

## 🐍 Python Solutions

**Python tests:** [`Solution2487_RemoveNodesFromLinkedList_Approach1_test.py`](../../../../../../test/python/linked_list/lc_2487_remove_nodes_from_linked_list/Solution2487_RemoveNodesFromLinkedList_Approach1_test.py) · [`Solution2487_RemoveNodesFromLinkedList_Approach2_test.py`](../../../../../../test/python/linked_list/lc_2487_remove_nodes_from_linked_list/Solution2487_RemoveNodesFromLinkedList_Approach2_test.py) · [`Solution2487_RemoveNodesFromLinkedList_Approach3_test.py`](../../../../../../test/python/linked_list/lc_2487_remove_nodes_from_linked_list/Solution2487_RemoveNodesFromLinkedList_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2487_RemoveNodesFromLinkedList_Approach1.py`](./Solution2487_RemoveNodesFromLinkedList_Approach1.py)

```python
class Solution2487_RemoveNodesFromLinkedList_Approach1:
    def removeNodes(self, head: Optional[ListNode]) -> Optional[ListNode]:
        stack = []
        current = head

        # Add nodes to the stack
        while current:
            stack.append(current)
            current = current.next

        current = stack.pop()
        maximum = current.val
        result_list = ListNode(maximum)

        # Remove nodes from the stack and add to result
        while stack:
            current = stack.pop()
            # Current should not be added to the result
            if current.val < maximum:
                continue
            # Add new node with current's value to front of the result
            else:
                new_node = ListNode(current.val)
                new_node.next = result_list
                result_list = new_node
                maximum = current.val

        return result_list
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2487_RemoveNodesFromLinkedList_Approach2.py`](./Solution2487_RemoveNodesFromLinkedList_Approach2.py)

```python
class Solution2487_RemoveNodesFromLinkedList_Approach2:
    def removeNodes(self, head: Optional[ListNode]) -> Optional[ListNode]:
        # Base case, reached end of the list
        if head is None or head.next is None:
            return head

        # Recursive call
        next_node = self.removeNodes(head.next)

        # If the next node has greater value than head, delete the head
        # Return next node, which removes the current head and 
        # makes next the new head
        if head.val < next_node.val:
            return next_node

        # Keep the head
        head.next = next_node
        return head
```

### 🐍 Python 3: Official Editorial #3 — [`Solution2487_RemoveNodesFromLinkedList_Approach3.py`](./Solution2487_RemoveNodesFromLinkedList_Approach3.py)

```python
class Solution2487_RemoveNodesFromLinkedList_Approach3:
    def reverse_list(self, head):
        prev = None
        current = head
        next_temp = None

        # Set each node's next pointer to the previous node
        while current:
            next_temp = current.next
            current.next = prev
            prev = current
            current = next_temp

        return prev

    def removeNodes(self, head: Optional[ListNode]) -> Optional[ListNode]:
        # Reverse the original linked list
        head = self.reverse_list(head)

        maximum = 0
        prev = None
        current = head

        # Traverse the list deleting nodes
        while current:
            maximum = max(maximum, current.val)

            # Delete nodes that are smaller than maximum
            if current.val < maximum:
                # Delete current by skipping
                prev.next = current.next
                deleted = current
                current = current.next
                deleted.next = None

            # Current does not need to be deleted
            else:
                prev = current
                current = current.next

        # Reverse and return the modified linked list
        return self.reverse_list(head)
```
