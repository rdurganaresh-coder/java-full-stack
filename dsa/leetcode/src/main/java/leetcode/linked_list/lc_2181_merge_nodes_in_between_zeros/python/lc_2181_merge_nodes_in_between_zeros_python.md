[← Back to Linked Lists](../../README.md)

# 🧩 #2181 — Merge Nodes in Between Zeros (Python)

## 📖 Problem Statement

You are given the `head` of a linked list, which contains a series of integers **separated** by `0`'s. The **beginning** and **end** of the linked list will have `Node.val == 0`.

For **every** two consecutive `0`'s, **merge** all the nodes lying in between them into a single node whose value is the **sum** of all the merged nodes. The modified list should not contain any `0`'s.

Return _the_ `head` _of the modified linked list_.

**Example 1:**

![](../java/images/lc_2181_merge_nodes_in_between_zeros_img1.png)
    
    
    **Input:** head = [0,3,1,0,4,5,2,0]
    **Output:** [4,11]
    **Explanation:** 
    The above figure represents the given linked list. The modified list contains
    - The sum of the nodes marked in green: 3 + 1 = 4.
    - The sum of the nodes marked in red: 4 + 5 + 2 = 11.
    

**Example 2:**

![](../java/images/lc_2181_merge_nodes_in_between_zeros_img2.png)
    
    
    **Input:** head = [0,1,0,3,0,2,2,0]
    **Output:** [1,3,4]
    **Explanation:** 
    The above figure represents the given linked list. The modified list contains
    - The sum of the nodes marked in green: 1 = 1.
    - The sum of the nodes marked in red: 3 = 3.
    - The sum of the nodes marked in yellow: 2 + 2 = 4.
    

**Constraints:**

  * The number of nodes in the list is in the range `[3, 2 * 10^5]`.
  * `0 <= Node.val <= 1000`
  * There are **no** two consecutive nodes with `Node.val == 0`.
  * The **beginning** and **end** of the linked list have `Node.val == 0`.

---

## 🐍 Python Solutions

**Python tests:** [`Solution2181_MergeNodesInBetweenZeros_Approach1_test.py`](../../../../../../test/python/linked_list/lc_2181_merge_nodes_in_between_zeros/Solution2181_MergeNodesInBetweenZeros_Approach1_test.py) · [`Solution2181_MergeNodesInBetweenZeros_Approach2_test.py`](../../../../../../test/python/linked_list/lc_2181_merge_nodes_in_between_zeros/Solution2181_MergeNodesInBetweenZeros_Approach2_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2181_MergeNodesInBetweenZeros_Approach1.py`](./Solution2181_MergeNodesInBetweenZeros_Approach1.py)

```python
class Solution2181_MergeNodesInBetweenZeros_Approach1:
    def mergeNodes(self, head):
        # Initialize a sentinel/dummy node with the first non-zero value.
        modify = head.next
        next_sum = modify

        while next_sum:
            sum = 0
            # Find the sum of all nodes until you encounter a 0.
            while next_sum.val != 0:
                sum += next_sum.val
                next_sum = next_sum.next

            # Assign the sum to the current node's value.
            modify.val = sum
            # Move nextSum to the first non-zero value of the next block.
            next_sum = next_sum.next
            # Move modify also to this node.
            modify.next = next_sum
            modify = modify.next
        return head.next
```

### 🐍 Python 2: Official Editorial #2 — [`Solution2181_MergeNodesInBetweenZeros_Approach2.py`](./Solution2181_MergeNodesInBetweenZeros_Approach2.py)

```python
class Solution2181_MergeNodesInBetweenZeros_Approach2:
    def mergeNodes(self, head):
        # Start with the first non-zero value.
        head = head.next
        if not head:
            return head

        # Initialize a dummy head node.
        temp = head
        sum = 0
        while temp.val != 0:
            sum += temp.val
            temp = temp.next

        # Store the sum in head's value.
        head.val = sum
        # Store head's next node as the recursive result for temp node.
        head.next = self.mergeNodes(temp)
        return head
```
