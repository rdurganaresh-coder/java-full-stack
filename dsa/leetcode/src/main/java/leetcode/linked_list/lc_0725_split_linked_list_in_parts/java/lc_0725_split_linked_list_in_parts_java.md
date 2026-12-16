<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #725 — Split Linked List in Parts

### *Linked Lists · Linked List*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#725** | 🟡 Medium | Linked List | [`Solution0725_SplitLinkedListInParts_Approach1.java`](./Solution0725_SplitLinkedListInParts_Approach1.java) · [`Solution0725_SplitLinkedListInParts_Approach2.java`](./Solution0725_SplitLinkedListInParts_Approach2.java) · [`Solution0725_SplitLinkedListInParts_Approach3.java`](./Solution0725_SplitLinkedListInParts_Approach3.java) | [Open Problem](https://leetcode.com/problems/split-linked-list-in-parts/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `head` of a singly linked list and an integer `k`, split the linked list into `k` consecutive linked list parts.

The length of each part should be as equal as possible: no two parts should have a size differing by more than one. This may lead to some parts being null.

The parts should be in the order of occurrence in the input list, and parts occurring earlier should always have a size greater than or equal to parts occurring later.

Return _an array of the_`k` _parts_.

**Example 1:**

![](./images/lc_0725_split_linked_list_in_parts_img1.jpg)
    
    
    **Input:** head = [1,2,3], k = 5
    **Output:** [[1],[2],[3],[],[]]
    **Explanation:**
    The first element output[0] has output[0].val = 1, output[0].next = null.
    The last element output[4] is null, but its string representation as a ListNode is [].
    

**Example 2:**

![](./images/lc_0725_split_linked_list_in_parts_img2.jpg)
    
    
    **Input:** head = [1,2,3,4,5,6,7,8,9,10], k = 3
    **Output:** [[1,2,3,4],[5,6,7],[8,9,10]]
    **Explanation:**
    The input has been split into consecutive parts with size difference at most 1, and earlier parts are a larger size than the later parts.
    

**Constraints:**

  * The number of nodes in the list is in the range `[0, 1000]`.
  * `0 <= Node.val <= 1000`
  * `1 <= k <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0725_SplitLinkedListInParts_Approach1.java`](./Solution0725_SplitLinkedListInParts_Approach1.java)

```java
import java.util.*;

public class Solution0725_SplitLinkedListInParts_Approach1 {

    public ListNode[] splitListToParts(ListNode head, int k) {
        ListNode[] ans = new ListNode[k];

        // get total size of linked list
        int size = 0;
        ListNode current = head;
        while (current != null) {
            size++;
            current = current.next;
        }

        // minimum size for the k parts
        int splitSize = size / k;

        // Remaining nodes after splitting the k parts evenly.
        // These will be distributed to the first (size % k) nodes
        int numRemainingParts = size % k;

        current = head;
        for (int i = 0; i < k; i++) {
            // create the i-th part
            ListNode newPart = new ListNode(0);
            ListNode tail = newPart;

            int currentSize = splitSize;
            if (numRemainingParts > 0) {
                numRemainingParts--;
                currentSize++;
            }
            int j = 0;
            while (j < currentSize) {
                tail.next = new ListNode(current.val);
                tail = tail.next;
                j++;
                current = current.next;
            }
            ans[i] = newPart.next;
        }

        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0725_SplitLinkedListInParts_Approach2.java`](./Solution0725_SplitLinkedListInParts_Approach2.java)

```java
import java.util.*;

public class Solution0725_SplitLinkedListInParts_Approach2 {

    public ListNode[] splitListToParts(ListNode head, int k) {
        ListNode[] ans = new ListNode[k];

        // get total size of linked list
        int size = 0;
        ListNode current = head;
        while (current != null) {
            size++;
            current = current.next;
        }

        // minimum size for the k parts
        int splitSize = size / k;

        // Remaining nodes after splitting the k parts evenly.
        // These will be distributed to the first (size % k) nodes
        int numRemainingParts = size % k;

        current = head;
        ListNode prev = current;
        for (int i = 0; i < k; i++) {
            // create the i-th part
            ListNode newPart = current;
            // calculate size of i-th part
            int currentSize = splitSize;
            if (numRemainingParts > 0) {
                numRemainingParts--;
                currentSize++;
            }

            // traverse to end of new part
            int j = 0;
            while (j < currentSize) {
                prev = current;
                current = current.next;
                j++;
            }
            // cut off the rest of linked list
            if (prev != null) {
                prev.next = null;
            }

            ans[i] = newPart;
        }

        return ans;
    }
}
```

### 💡 Approach 3: 【Video】Simple and Easy Solution  - Python, JavaScript, Java, C++ — [`Solution0725_SplitLinkedListInParts_Approach3.java`](./Solution0725_SplitLinkedListInParts_Approach3.java)

#### 📝 Explanation

**Intuition**

Calculate length of linked list and get length of each sub list.

---

**Solution Video**

**Please subscribe to my channel from here. I have 256 videos as of September 6th, 2023.**

**In the video, the steps of approach below are visualized using diagrams and drawings. I'm sure you understand the solution easily!**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

---

**Approach**

This is based on Python. Other might be different a bit.

1. **Calculate the length of the linked list**
   - Initialize a variable `length` to 0 to keep track of the number of nodes in the linked list.
   - Initialize a pointer `current` to the head of the linked list.
   - Use a `while` loop to traverse the linked list while updating `current` and incrementing `length` for each node in the list.

2. **Determine the size of each part**
   - Calculate `part_size` by dividing `length` by `k`. This gives you the base size of each part.
   - Calculate `larger_parts` by taking the remainder of `length` divided by `k`. This represents the number of parts that will have one extra element.

3. **Split the linked list into parts**
   - Initialize an empty list `result` to store the resulting linked list parts.
   - Reset the `current` pointer to the head of the linked list.
   - Use a `for` loop to iterate `k` times, where `k` is the number of parts to split the list into.
   - Calculate `sublist_size` based on whether the current part (`i`) should have an extra element. If `i` is less than `larger_parts`, add 1 to `part_size`; otherwise, use `part_size`.
   - If `sublist_size` is 0 (which can happen if `k` is greater than the length of the linked list), append `None` to the `result` list to represent an empty part.
   - Otherwise, create a `sublist_head` pointer to the current node, which will be the head of the sublist.
   - Use a nested `for` loop to traverse the sublist until you reach the end of the sublist (which is `sublist_size - 1` nodes). Update the `current` pointer accordingly.
   - Store the next node (`next_node`) after the sublist in `next_node`.
   - Set the `next` pointer of the current node to `None` to separate the sublist from the original list.
   - Append the `sublist_head` to the `result` list, representing one of the parts of the split linked list.
   - Update the `current` pointer to `next_node` to prepare for the next iteration.

4. **Return the result**
   - Return the `result` list, which contains the linked list split into parts.

This algorithm takes a linked list, calculates its length, determines the size of each part based on the desired number of parts, and then splits the linked list into those parts while maintaining the original order of elements.

**Complexity**

- Time complexity: O(n) or O(n + k)
Depends on size of n and k.

- Space complexity: O(k)

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/split-linked-list-in-parts/solutions/6280258/)_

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
public class Solution0725_SplitLinkedListInParts_Approach3 {
    public ListNode[] splitListToParts(ListNode head, int k) {
        // Step 1: Calculate the length of the linked list
        int length = 0;
        ListNode current = head;
        while (current != null) {
            length += 1;
            current = current.next;
        }

        // Step 2: Determine the size of each part
        int partSize = length / k;
        int largerParts = length % k;

        // Initialize an array to store the results
        ListNode[] result = new ListNode[k];

        // Step 3: Split the linked list into parts
        current = head;
        for (int i = 0; i < k; i++) {
            int sublistSize = (i < largerParts) ? (partSize + 1) : partSize;
            if (sublistSize == 0) {
                result[i] = null;
            } else {
                ListNode sublistHead = current;
                for (int j = 0; j < sublistSize - 1; j++) {
                    current = current.next;
                }
                ListNode nextNode = current.next;
                current.next = null;
                result[i] = sublistHead;
                current = nextNode;
            }
        }

        return result;        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0725_SplitLinkedListInParts_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0725_split_linked_list_in_parts/java/Solution0725_SplitLinkedListInParts_Approach1Test.java)
- [`Solution0725_SplitLinkedListInParts_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0725_split_linked_list_in_parts/java/Solution0725_SplitLinkedListInParts_Approach2Test.java)
- [`Solution0725_SplitLinkedListInParts_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0725_split_linked_list_in_parts/java/Solution0725_SplitLinkedListInParts_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
