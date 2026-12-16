<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #817 — Linked List Components

### *Linked Lists · Array, Hash Table, Linked List*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#817** | 🟡 Medium | Array, Hash Table, Linked List | [`Solution0817_LinkedListComponents.java`](./Solution0817_LinkedListComponents.java) | [Open Problem](https://leetcode.com/problems/linked-list-components/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `head` of a linked list containing unique integer values and an integer array `nums` that is a subset of the linked list values.

Return the number of **connected** **components** in `nums`. A connected component is a non-empty, maximal sequence of **consecutive** nodes in the linked list such that every node's value belongs to nums.

**Example 1:**

![](./images/lc_0817_linked_list_components_img1.jpg)
    
    
    **Input:** head = [0,1,2,3], nums = [0,1,3]
    **Output:** 2
    **Explanation:** 0 and 1 are connected, so [0, 1] and [3] are the two connected components.
    

**Example 2:**

![](./images/lc_0817_linked_list_components_img2.jpg)
    
    
    **Input:** head = [0,1,2,3,4], nums = [0,3,1,4]
    **Output:** 2
    **Explanation:** 0 and 1 are connected, 3 and 4 are connected, so [0, 1] and [3, 4] are the two connected components.
    

**Constraints:**

  * The number of nodes in the linked list is `n`.
  * `1 <= n <= 10^4`
  * `0 <= Node.val < n`
  * All the values `Node.val` are **unique**.
  * `1 <= nums.length <= n`
  * `0 <= nums[i] < n`
  * All the values of `nums` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0817_LinkedListComponents.java`](./Solution0817_LinkedListComponents.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Step-by-Step Explanation**

1. **Input and Data Structures:**
   - The function takes in a pointer to the head of a linked list (`head`) and a vector of integers (`nums`).
   - An unordered map `M` is used to store the presence of each number in `nums`.

2. **Populate the Map:**

   - Iterate through each number in `nums` and increment its count in the map `M`.
   - This map helps in quickly checking if a number is part of `nums`.

3. **Initialize Variables:**

   - `res` is used to count the number of connected components.
   - `flag` is a boolean variable to keep track of whether we are currently traversing a component.

4. **Traverse the Linked List:**

   - Loop through each node of the linked list using the `head` pointer.
   - If the current node\'s value is not in `nums` (`M[head->val] == 0`) and `flag` is `true` (indicating the end of a component), increment `res` and set `flag` to `false`.
   - If the current node\'s value is in `nums` (`M[head->val] == 1`), set `flag` to `true` (indicating the start or continuation of a component).
   - Move to the next node in the list.

5. **Final Check:**

   - After the loop, if `flag` is still `true`, it means there was an ongoing component that ended at the last node. Increment `res` to account for this final component.

6. **Return the Result:**

   - Return the total number of connected components.

**Summary**

The code effectively uses a hash map for quick lookups to determine if a node\'s value is part of the `nums` list. It uses a boolean flag to keep track of whether it\'s traversing a component and increments the result whenever it encounters the end of a component. The approach ensures that each node is processed in constant time, leading to an overall time complexity of O(N), where N is the number of nodes in the linked list.

**Complexity**

- Time complexity: `O(n+k)`

- Space complexity: `O(k)`

**Please upvote if it helped you !!**

_Explanation source: [original post](https://leetcode.com/problems/linked-list-components/solutions/5413354/)_

```java
import java.util.*;

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
public class Solution0817_LinkedListComponents {
    public int numComponents(ListNode head, int[] nums) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0817_LinkedListComponentsTest.java`](../../../../../../test/java/leetcode/linked_list/lc_0817_linked_list_components/java/Solution0817_LinkedListComponentsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
