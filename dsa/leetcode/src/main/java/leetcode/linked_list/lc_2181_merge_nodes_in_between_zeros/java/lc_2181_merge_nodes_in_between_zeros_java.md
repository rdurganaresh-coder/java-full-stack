<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #2181 — Merge Nodes in Between Zeros

### *Linked Lists · Linked List, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2181** | 🟡 Medium | Linked List, Simulation | [`Solution2181_MergeNodesInBetweenZeros_Approach1.java`](./Solution2181_MergeNodesInBetweenZeros_Approach1.java) · [`Solution2181_MergeNodesInBetweenZeros_Approach2.java`](./Solution2181_MergeNodesInBetweenZeros_Approach2.java) | [Open Problem](https://leetcode.com/problems/merge-nodes-in-between-zeros/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `head` of a linked list, which contains a series of integers **separated** by `0`'s. The **beginning** and **end** of the linked list will have `Node.val == 0`.

For **every** two consecutive `0`'s, **merge** all the nodes lying in between them into a single node whose value is the **sum** of all the merged nodes. The modified list should not contain any `0`'s.

Return _the_ `head` _of the modified linked list_.

**Example 1:**

![](./images/lc_2181_merge_nodes_in_between_zeros_img1.png)
    
    
    **Input:** head = [0,3,1,0,4,5,2,0]
    **Output:** [4,11]
    **Explanation:** 
    The above figure represents the given linked list. The modified list contains
    - The sum of the nodes marked in green: 3 + 1 = 4.
    - The sum of the nodes marked in red: 4 + 5 + 2 = 11.
    

**Example 2:**

![](./images/lc_2181_merge_nodes_in_between_zeros_img2.png)
    
    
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

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2181_MergeNodesInBetweenZeros_Approach1.java`](./Solution2181_MergeNodesInBetweenZeros_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

**To watch the video please click on "Watch On Youtube" option  available the left bottom corner of the thumbnail.**

<!-- **If you want a video for this question please write in the comments** -->

Follow me on Instagram : https://www.instagram.com/divyansh.nishad/

---

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires modifying a linked list by merging nodes between consecutive zeroes into a single node whose value is the sum of all the nodes being merged. The resulting list should exclude all zeroes.

The key insight is to traverse the list, keep summing values between zeroes, and replace the starting zero\'s next node with the computed sum. This ensures that the new list is constructed as we traverse, excluding the zeroes.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Initialization**: Start with a dummy node that helps simplify edge cases and begin traversal from the node next to the head.
2. **Traversal and Summation**:
   - Iterate through the list and keep summing values until encountering a zero.
   - Each time a zero is encountered (indicating the end of a segment), update the next node to hold the computed sum and skip to the next segment.
3. **List Update**:
   - After computing the sum for a segment, link the last node of the current segment to the first node of the next segment to exclude the zeroes.
4. **Termination**:
   - Ensure the new list is properly terminated by setting the next of the last node to null.

**Complexity**

- **Time Complexity**: O(n) where n is the number of nodes in the linked list. We traverse the list once.
- **Space Complexity**: O(1) because we only use a few additional pointers and integer variables for summing, without extra data structures.

**Step by Step Explanation**

The linked list we start with: `0 -> 3 -> 1 -> 0 -> 4 -> 5 -> 2 -> 0`

| Step | Current Node | Action | Sum | Modified List | Next Node |
|------|---------------|--------|-----|----------------|-----------|
| 1    | 0             | Initialize pointers | 0   |  | 3 |
| 2    | 3             | Add to sum | 3   |  | 1 |
| 3    | 1             | Add to sum | 4   |  | 0 |
| 4    | 0             | Create new node with sum | 4   | 4 | 4 |
| 5    | 4             | Add to sum | 4   | 4 | 5 |
| 6    | 5             | Add to sum | 9   | 4 | 2 |
| 7    | 2             | Add to sum | 11  | 4 | 0 |
| 8    | 0             | Create new node with sum | 11  | 4 -> 11 | null |
| 9    | null          | End |  | 4 -> 11 |  |

**Steps**

1. **Step 1**: Initialize pointers. We skip the initial 0 and start from the next node (3). Set `modify` and `nextSum` to this node.
2. **Step 2 & 3**: Traverse nodes and accumulate the sum until the next 0 is encountered. For nodes 3 and 1, sum becomes 4.
3. **Step 4**: When a 0 is encountered, create a new node with the accumulated sum (4). Move `modify` and `nextSum` pointers to the next non-zero node (4).
4. **Step 5, 6 & 7**: Repeat the process for the next block. Traverse nodes 4, 5, and 2, accumulating their sum to 11.
5. **Step 8**: When the next 0 is encountered, create a new node with the sum (11). As there are no more nodes, the process ends.
6. **Step 9**: The resulting modified list is `[4, 11]`.

_Explanation source: [original post](https://leetcode.com/problems/merge-nodes-in-between-zeros/solutions/5412053/)_

```java
import java.util.*;

public class Solution2181_MergeNodesInBetweenZeros_Approach1 {

    public ListNode mergeNodes(ListNode head) {
        // Initialize a sentinel/dummy node with the first non-zero value.
        ListNode modify = head.next;
        ListNode nextSum = modify;

        while (nextSum != null) {
            int sum = 0;
            // Find the sum of all nodes until you encounter a 0.
            while (nextSum.val != 0) {
                sum += nextSum.val;
                nextSum = nextSum.next;
            }

            // Assign the sum to the current node's value.
            modify.val = sum;
            // Move nextSum to the first non-zero value of the next block.
            nextSum = nextSum.next;
            // Move modify also to this node.
            modify.next = nextSum;
            modify = modify.next;
        }
        return head.next;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2181_MergeNodesInBetweenZeros_Approach2.java`](./Solution2181_MergeNodesInBetweenZeros_Approach2.java)

```java
import java.util.*;

public class Solution2181_MergeNodesInBetweenZeros_Approach2 {

    public ListNode mergeNodes(ListNode head) {
        // Start with the first non-zero value.
        head = head.next;
        if (head == null) {
            return head;
        }

        // Initialize a dummy head node.
        ListNode temp = head;
        int sum = 0;
        while (temp.val != 0) {
            sum += temp.val;
            temp = temp.next;
        }

        // Store the sum in head's value.
        head.val = sum;
        // Store head's next node as the recursive result for temp node.
        head.next = mergeNodes(temp);
        return head;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2181_MergeNodesInBetweenZeros_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_2181_merge_nodes_in_between_zeros/java/Solution2181_MergeNodesInBetweenZeros_Approach1Test.java)
- [`Solution2181_MergeNodesInBetweenZeros_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_2181_merge_nodes_in_between_zeros/java/Solution2181_MergeNodesInBetweenZeros_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
