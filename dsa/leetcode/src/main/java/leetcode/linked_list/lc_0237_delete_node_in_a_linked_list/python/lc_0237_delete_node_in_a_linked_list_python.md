[← Back to Linked Lists](../../README.md)

# 🧩 #237 — Delete Node in a Linked List (Python)

## 📖 Problem Statement

There is a singly-linked list `head` and we want to delete a node `node` in it.

You are given the node to be deleted `node`. You will **not be given access** to the first node of `head`.

All the values of the linked list are **unique** , and it is guaranteed that the given node `node` is not the last node in the linked list.

Delete the given node. Note that by deleting the node, we do not mean removing it from memory. We mean:

  * The value of the given node should not exist in the linked list.
  * The number of nodes in the linked list should decrease by one.
  * All the values before `node` should be in the same order.
  * All the values after `node` should be in the same order.



**Custom testing:**

  * For the input, you should provide the entire linked list `head` and the node to be given `node`. `node` should not be the last node of the list and should be an actual node in the list.
  * We will build the linked list and pass the node to your function.
  * The output will be the entire list after calling your function.



**Example 1:**

![](../java/images/lc_0237_delete_node_in_a_linked_list_img1.jpg)
    
    
    **Input:** head = [4,5,1,9], node = 5
    **Output:** [4,1,9]
    **Explanation:** You are given the second node with value 5, the linked list should become 4 -> 1 -> 9 after calling your function.
    

**Example 2:**

![](../java/images/lc_0237_delete_node_in_a_linked_list_img2.jpg)
    
    
    **Input:** head = [4,5,1,9], node = 1
    **Output:** [4,5,9]
    **Explanation:** You are given the third node with value 1, the linked list should become 4 -> 5 -> 9 after calling your function.
    

**Constraints:**

  * The number of the nodes in the given list is in the range `[2, 1000]`.
  * `-1000 <= Node.val <= 1000`
  * The value of each node in the list is **unique**.
  * The `node` to be deleted is **in the list** and is **not a tail** node.

---

## 🐍 Python Solutions

**Python tests:** [`Solution0237_DeleteNodeInALinkedList_Approach1_test.py`](../../../../../../test/python/linked_list/lc_0237_delete_node_in_a_linked_list/Solution0237_DeleteNodeInALinkedList_Approach1_test.py) · [`Solution0237_DeleteNodeInALinkedList_Approach2_test.py`](../../../../../../test/python/linked_list/lc_0237_delete_node_in_a_linked_list/Solution0237_DeleteNodeInALinkedList_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0237_DeleteNodeInALinkedList_Approach1.py`](./Solution0237_DeleteNodeInALinkedList_Approach1.py)

```python
class Solution0237_DeleteNodeInALinkedList_Approach1:
    def deleteNode(self, node):
        # Overwrite data of next node on current node.
        node.val = node.next.val
        # Make current node point to next of next node.
        node.next = node.next.next
```

### 🐍 Python 2: Beats 100% 🔥|| Smart Solution 😎|| Notes++ || Java ,C++,Python O(1) — [`Solution0237_DeleteNodeInALinkedList_Approach2.py`](./Solution0237_DeleteNodeInALinkedList_Approach2.py)

#### 📝 Explanation

**Understanding the problem**

◮You are given a node that needs to be deleted.
◮You do not have access to the head of the linked list.
◮The usual approach (modifying the previous node’s next pointer) is not possible since we don’t have a reference to the previous node.
**Intuition**

First approach tries to propagate the values of the next nodes forward to effectively remove the given node from the linked list. You do this by:

Copying the value of the next node into the current node.
Shifting each node’s value forward until reaching the last node.
Finally, removing the last node by updating the prev.next pointer.
This method mimics a "shift left" operation, where every node takes the value of the next node, and the last node is removed to maintain the structure of the linked list.

🔴 Why this is problematic?

It unnecessarily iterates through the entire remaining part of the list.
Deleting the last node this way is inefficient and incorrect because you don't have access to the node before the one to be deleted initially.

Intuition of the Correct Approach 🔥
Instead of shifting all values, we directly copy the value of the next node into the current node and delete the next node in O(1) time.

Think of the linked list as a chain of connected nodes.
Instead of shifting everything, we steal the value of the next node and then bypass it.
This effectively "deletes" the given node while maintaining the list structure in constant time.
✅ Why this is better?

O(1) time complexity instead of O(n).
No unnecessary iterations over the linked list.
Simple and direct implementation without needing extra tracking variables like prev.

**Complexity**

**Notes**

_Explanation source: [original post](https://leetcode.com/problems/delete-node-in-a-linked-list/solutions/6511385/)_

```python
class Solution0237_DeleteNodeInALinkedList_Approach2:
    def deleteNode(self, node: 'ListNode') -> None:
        if not node or not node.next:
            return  # Edge case: last node can't be deleted this way

        node.val = node.next.val  # Copy next node's value
        node.next = node.next.next  # Skip the next node, effectively deleting it
```
