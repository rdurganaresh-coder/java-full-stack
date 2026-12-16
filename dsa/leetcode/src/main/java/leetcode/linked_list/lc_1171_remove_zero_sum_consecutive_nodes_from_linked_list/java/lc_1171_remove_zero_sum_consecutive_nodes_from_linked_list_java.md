<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #1171 — Remove Zero Sum Consecutive Nodes from Linked List

### *Linked Lists · Hash Table, Linked List*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1171** | 🟡 Medium | Hash Table, Linked List | [`Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach1.java`](./Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach1.java) · [`Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach2.java`](./Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach2.java) · [`Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach3.java`](./Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach3.java) | [Open Problem](https://leetcode.com/problems/remove-zero-sum-consecutive-nodes-from-linked-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach1.java`](./Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The intuition behind this approach is to use the concept of prefix sum combined with a hash map. A prefix sum here represents the cumulative sum of the nodes from the start up to the current node. By storing these prefix sums and their corresponding nodes in a hash map, we can easily identify parts of the list that sum up to zero. When we encounter a prefix sum that we\'ve seen before, it indicates that the sum of the nodes between the previous occurrence and the current node is zero, and those nodes can be removed.

**Approach**

1.    Initialize a dummy head node (result) to simplify edge cases, such as when the starting elements of the list sum to zero.
2.    Traverse the linked list, calculating the cumulative or prefix sum of node values as you go.
3.    Use a hash map to keep track of the first occurrence of each prefix sum and the corresponding node.
4.    If a prefix sum is encountered that already exists in the map, it indicates the sublist from the next of the stored node up to the current node sums to zero. Remove this sublist by linking the stored node\'s next pointer to the current node\'s next.
5.    After adjusting pointers, continue traversing the list from the next node.
**Complexity**

-    Time complexity: O(n)O(n) - The entire list is traversed only once.
-    Space complexity: O(n)O(n) - In the worst case, the hash map could store an entry for each node if no zero-sum sublists are found or if they are found at the end.

**WORTH FOR AN UPVOTE ? :)**

_Explanation source: [original post](https://leetcode.com/problems/remove-zero-sum-consecutive-nodes-from-linked-list/solutions/4862118/)_

```java
import java.util.*;

public class Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach1 {
    public ListNode removeZeroSumSublists(ListNode head) {
        ListNode front = new ListNode(0, head);
        ListNode start = front;

        while (start != null) {
            int prefixSum = 0;
            ListNode end = start.next;

            while (end != null) {
                // Add end's value to the prefix sum
                prefixSum += end.val;
                // Delete zero sum consecutive sequence 
                // by setting node before sequence to node after
                if (prefixSum == 0) {
                    start.next = end.next;
                }
                end = end.next;
            }

            start = start.next;
        }
        return front.next;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach2.java`](./Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach2.java)

```java
import java.util.*;

public class Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach2 {
    public ListNode removeZeroSumSublists(ListNode head) {
        ListNode front = new ListNode(0, head);
        ListNode current = front;
        int prefixSum = 0;
        Map<Integer, ListNode> prefixSumToNode = new HashMap<>();
        prefixSumToNode.put(0, front);

        // Calculate the prefix sum for each node and add to the hashmap
        // Duplicate prefix sum values will be replaced
        while (current != null) {
            prefixSum += current.val;
            prefixSumToNode.put(prefixSum, current);
            current = current.next;
        }

        // Reset prefix sum and current
        prefixSum = 0;
        current = front;

        // Delete zero sum consecutive sequences 
        // by setting node before sequence to node after
        while (current != null) {
            prefixSum += current.val;
            current.next = prefixSumToNode.get(prefixSum).next;
            current = current.next;
        }
        return front.next; 
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach3.java`](./Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach3.java)

```java
import java.util.*;

public class Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach3 {
    public ListNode removeZeroSumSublists(ListNode head) {
        ListNode front = new ListNode(0, head);
        ListNode current = front;
        int prefixSum = 0;
        Map<Integer, ListNode> prefixSumToNode = new HashMap<>();
        while (current != null) {
            // Add current's value to the prefix sum
            prefixSum += current.val;

            // If prefixSum is already in  the hashmap, 
            // we have found a zero-sum sequence:
             if (prefixSumToNode.containsKey(prefixSum)) {
                ListNode prev = prefixSumToNode.get(prefixSum);
                current = prev.next;

                // Delete zero sum nodes from hashmap
                // to prevent incorrect deletions from linked list
                int p =  prefixSum + current.val;
                while (p != prefixSum) {
                    prefixSumToNode.remove(p); 
                    current = current.next;
                    p +=  current.val;
                }

                // Make connection from the node before 
                // the zero sum sequence to the node after
                prev.next = current.next;
            } else {
                // Add new prefixSum to hashmap
                prefixSumToNode.put(prefixSum, current);
            }
            // Progress to next element in list
            current = current.next;
        }
        return front.next;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_1171_remove_zero_sum_consecutive_nodes_from_linked_list/java/Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach1Test.java)
- [`Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_1171_remove_zero_sum_consecutive_nodes_from_linked_list/java/Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach2Test.java)
- [`Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_1171_remove_zero_sum_consecutive_nodes_from_linked_list/java/Solution1171_RemoveZeroSumConsecutiveNodesFromLinkedList_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
