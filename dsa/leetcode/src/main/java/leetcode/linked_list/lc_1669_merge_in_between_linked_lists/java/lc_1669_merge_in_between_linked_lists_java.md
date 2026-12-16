<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #1669 — Merge In Between Linked Lists

### *Linked Lists · Linked List*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1669** | 🟡 Medium | Linked List | [`Solution1669_MergeInBetweenLinkedLists_Approach1.java`](./Solution1669_MergeInBetweenLinkedLists_Approach1.java) · [`Solution1669_MergeInBetweenLinkedLists_Approach2.java`](./Solution1669_MergeInBetweenLinkedLists_Approach2.java) · [`Solution1669_MergeInBetweenLinkedLists_Approach3.java`](./Solution1669_MergeInBetweenLinkedLists_Approach3.java) | [Open Problem](https://leetcode.com/problems/merge-in-between-linked-lists/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two linked lists: `list1` and `list2` of sizes `n` and `m` respectively.

Remove `list1`'s nodes from the `a^th` node to the `b^th` node, and put `list2` in their place.

The blue edges and nodes in the following figure indicate the result:

![](./images/lc_1669_merge_in_between_linked_lists_img1.png)

_Build the result list and return its head._

**Example 1:**

![](./images/lc_1669_merge_in_between_linked_lists_img2.png)
    
    
    **Input:** list1 = [10,1,13,6,9,5], a = 3, b = 4, list2 = [1000000,1000001,1000002]
    **Output:** [10,1,13,1000000,1000001,1000002,5]
    **Explanation:** We remove the nodes 3 and 4 and put the entire list2 in their place. The blue edges and nodes in the above figure indicate the result.
    

**Example 2:**

![](./images/lc_1669_merge_in_between_linked_lists_img3.png)
    
    
    **Input:** list1 = [0,1,2,3,4,5,6], a = 2, b = 5, list2 = [1000000,1000001,1000002,1000003,1000004]
    **Output:** [0,1,1000000,1000001,1000002,1000003,1000004,6]
    **Explanation:** The blue edges and nodes in the above figure indicate the result.
    

**Constraints:**

  * `3 <= list1.length <= 10^4`
  * `1 <= a <= b < list1.length - 1`
  * `1 <= list2.length <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1669_MergeInBetweenLinkedLists_Approach1.java`](./Solution1669_MergeInBetweenLinkedLists_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**
* Assign `left` pointer as `list1` and traverse till you find `a` value
* Have `middle` pointer and traverse till you find `b` value
* Map the `left` to `list2` and traverse till the end
* At last assign the next element of the `list2` as the next element of the `middle` pointer

_Explanation source: [original post](https://leetcode.com/problems/merge-in-between-linked-lists/solutions/993116/)_

```java
import java.util.*;

public class Solution1669_MergeInBetweenLinkedLists_Approach1 {
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        List<Integer> mergeArray = new ArrayList<>();
        
        // Add list1 node values before `a` to the array.
        int index = 0;
        ListNode current1 = list1;
        while (index < a) {
            mergeArray.add(current1.val);
            current1 = current1.next;
            index++;
        }

        // Add list2 node values to the array
        ListNode current2 = list2;
        while (current2 != null) {
            mergeArray.add(current2.val);
            current2 = current2.next;
        }

        // Find node b + 1
        while (index < b + 1) {
            current1 = current1.next;
            index++;
        }

        // Add list1 node values after `b` to the array.
        while (current1 != null) {
            mergeArray.add(current1.val);
            current1 = current1.next;
        }

        // Build a linked list with the result by iterating over the array
        // in reverse order and inserting new nodes to the front of the list
        ListNode resultList = null;
        for (int i = mergeArray.size() - 1; i >= 0; i--) {
            ListNode newNode = new ListNode(mergeArray.get(i), resultList);
            resultList = newNode;
        }
        return resultList;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1669_MergeInBetweenLinkedLists_Approach2.java`](./Solution1669_MergeInBetweenLinkedLists_Approach2.java)

```java
import java.util.*;

public class Solution1669_MergeInBetweenLinkedLists_Approach2 {
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        ListNode start = null;
        ListNode end = list1;

        // Set start to node a - 1 and end to node b
        for (int index = 0; index < b; index++) {
            if (index == a - 1) {
                start = end;
            }
            end = end.next;
        }
        // Connect the start node to list2
        start.next = list2;

        // Find the tail of list2
        while (list2.next != null) {
            list2 = list2.next;
        }
        // Set the tail of list2 to end.next
        list2.next = end.next;
        end.next = null;
        
        return list1;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1669_MergeInBetweenLinkedLists_Approach3.java`](./Solution1669_MergeInBetweenLinkedLists_Approach3.java)

```java
import java.util.*;

public class Solution1669_MergeInBetweenLinkedLists_Approach3 {
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        // Return the merge function with index = 0, start = null, and end = list1
        return merge(list1, a, b, list2, 0, null, list1);
    }

    private ListNode merge(ListNode list1, int a, int b, ListNode list2,
            int index, ListNode start, ListNode end) {
        // Set start to node a - 1
        if (index == a - 1) {
            start = end;
        }

        // Base case
        if (index == b) {
            // Connect the start node to list2
            start.next = list2;
            // Set the tail of list2 to end.next
            ListNode tailOfList2 = findTail(list2);
            tailOfList2.next = end.next;
            end.next = null;
            return list1;
        }

        return merge(list1, a, b, list2, index + 1, start, end.next);
    }

    private ListNode findTail(ListNode current) {
        if (current.next == null) {
            return current;
        }
        return findTail(current.next);
    }    
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1669_MergeInBetweenLinkedLists_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_1669_merge_in_between_linked_lists/java/Solution1669_MergeInBetweenLinkedLists_Approach1Test.java)
- [`Solution1669_MergeInBetweenLinkedLists_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_1669_merge_in_between_linked_lists/java/Solution1669_MergeInBetweenLinkedLists_Approach2Test.java)
- [`Solution1669_MergeInBetweenLinkedLists_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_1669_merge_in_between_linked_lists/java/Solution1669_MergeInBetweenLinkedLists_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
