<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #23 — Merge k Sorted Lists

### *Linked Lists · Linked List, Divide and Conquer, Heap (Priority Queue), Merge Sort, Tournament Sort*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#23** | 🔴 Hard | Linked List, Divide and Conquer, Heap (Priority Queue), Merge Sort, Tournament Sort | [`Solution0023_MergeKSortedLists_Approach1.java`](./Solution0023_MergeKSortedLists_Approach1.java) · [`Solution0023_MergeKSortedLists_Approach2.java`](./Solution0023_MergeKSortedLists_Approach2.java) · [`Solution0023_MergeKSortedLists_Approach3.java`](./Solution0023_MergeKSortedLists_Approach3.java) | [Open Problem](https://leetcode.com/problems/merge-k-sorted-lists/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of `k` linked-lists `lists`, each linked-list is sorted in ascending order.

_Merge all the linked-lists into one sorted linked-list and return it._

**Example 1:**
    
    
    **Input:** lists = [[1,4,5],[1,3,4],[2,6]]
    **Output:** [1,1,2,3,4,4,5,6]
    **Explanation:** The linked-lists are:
    [
      1->4->5,
      1->3->4,
      2->6
    ]
    merging them into one sorted linked list:
    1->1->2->3->4->4->5->6
    

**Example 2:**
    
    
    **Input:** lists = []
    **Output:** []
    

**Example 3:**
    
    
    **Input:** lists = [[]]
    **Output:** []
    

**Constraints:**

  * `k == lists.length`
  * `0 <= k <= 10^4`
  * `0 <= lists[i].length <= 500`
  * `-10^4 <= lists[i][j] <= 10^4`
  * `lists[i]` is sorted in **ascending order**.
  * The sum of `lists[i].length` will not exceed `10^4`.

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Merge two lists at a time — [`Solution0023_MergeKSortedLists_Approach1.java`](./Solution0023_MergeKSortedLists_Approach1.java)

#### 📝 Explanation

**Intuition**

Use the same logic of "Merge two sorted lists".

---

**Solution Video**

**[⭐️ #23 Merge k Sorted Lists video is available from here](https://youtu.be/2J2c3oGKBI4)**

Thank you for your support!

---

**Approach**

**First Iteration**

**Second Iteration**

---

⭐️ Points

- The code repeatedly merges pairs of linked lists until only one sorted linked list remains.
- It uses a helper function to merge two sorted linked lists.
- The process continues in a divide-and-conquer manner, reducing the problem size at each step.

---

We use the same logic of "Merge two sorted lists" when we merge two lists.

**[⭐️ #15 Merge Two Sorted Lists video is available from here](https://youtu.be/eaRfv5VY7sI)**

---

**Complexity**

- Time complexity: $$O(n log k)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

The given code merges `k` sorted linked lists into a single sorted linked list using a divide-and-conquer approach. Let's break down the algorithm step by step.

**Step 1: Initial Check**

1. **Check if the list of linked lists is empty or `None`**:

   - If `lists` is empty or `None`, return `None`.

**Step 2: Outer While Loop**

2. **Continue merging lists until only one list remains**:

   - This loop will continue until there is only one linked list left in the `lists`.

**Step 3: Inner For Loop**

3. **Merge pairs of lists**:

   - Initialize an empty list `temp` to store the merged lists.
   - Iterate over the `lists` in steps of 2:
     - `l1` is the current list.
     - `l2` is the next list, or `None` if it doesn't exist.
     - Merge `l1` and `l2` using the `merge_lists` function and append the result to `temp`.
   - Update `lists` to `temp`, reducing the number of lists by half.

**Step 4: Merge Two Lists**

4. **Merge two sorted linked lists**:

   - Initialize a dummy node `node` and a pointer `ans` to track the merged list.
   - Iterate while both `l1` and `l2` are not `None`:
     - Compare the values of `l1` and `l2`.
     - Append the smaller value to `node.next`.
     - Move the pointer of the list with the smaller value to the next node.
   - After the loop, append the remaining nodes of `l1` or `l2` to `node.next`.
   - Return the merged list starting from `ans.next` (excluding the dummy node).

**Step 5: Return the Result**

5. **Return the final merged list**:

   - After the while loop, `lists` will contain only one linked list, which is the fully merged sorted linked list.

---

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

_Explanation source: [original post](https://leetcode.com/problems/merge-k-sorted-lists/solutions/5425987/)_

```java
import java.util.*;

public class Solution0023_MergeKSortedLists_Approach1 {
    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) {
            return null;
        }

        while (lists.length > 1) {
            List<ListNode> temp = new ArrayList<>();
            for (int i = 0; i < lists.length; i += 2) {
                ListNode l1 = lists[i];
                ListNode l2 = i + 1 < lists.length ? lists[i + 1] : null;
                temp.add(mergeLists(l1, l2));
            }
            lists = temp.toArray(new ListNode[0]);
        }

        return lists[0];        
    }

    private ListNode mergeLists(ListNode l1, ListNode l2) {
        ListNode node = new ListNode();
        ListNode ans = node;

        while (l1 != null && l2 != null) {
            if (l1.val > l2.val) {
                node.next = l2;
                l2 = l2.next;
            } else {
                node.next = l1;
                l1 = l1.next;
            }
            node = node.next;
        }

        node.next = l1 != null ? l1 : l2;
        return ans.next;
    }    
}
```

### 💡 Approach 2: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0023_MergeKSortedLists_Approach2.java`](./Solution0023_MergeKSortedLists_Approach2.java)

#### 📝 Explanation

**Intuition**

1. The merge operation for two sorted lists is a well-known problem. If we repeatedly merge pairs of lists, the number of lists reduces by half after each pass.
2. This divide-and-conquer approach has a logarithmic number of merging passes ( log k ), and each merge operation processes  N total nodes.

---

**Algorithm**

1. **Divide**: Split the \( k \) lists into pairs and recursively merge them.
2. **Conquer**: Merge two sorted lists at each step using a helper function.
3. Repeat the process until only one merged list remains.

---

**Steps in Code**

1. Use a helper function to merge two sorted linked lists.
2. Implement a recursive function that divides the list of linked lists into two halves until the base case is reached (a single list or empty list).
3. Merge the two halves recursively.
4. Return the final merged list.

---

**Complexity**

- **Time Complexity**:  O(N log k)
  - \( N \): Total number of nodes across all lists.
  - \( log k \): Number of levels in the divide-and-conquer recursion tree.
- **Space Complexity**:  O(log k)  due to recursive function calls.

---

**C++**

---

**Java**

---

**Python**

---

**Explanation of Steps**

1. Start by dividing the \( k \) lists into smaller subgroups.
2. Merge subgroups using the `mergeTwoLists` helper function, which efficiently combines two sorted linked lists.
3. Continue merging until there’s only one list left.

_Explanation source: [original post](https://leetcode.com/problems/merge-k-sorted-lists/solutions/6124518/)_

```java
import java.util.*;

import java.util.List;
public class Solution0023_MergeKSortedLists_Approach2 {
    public ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        if (l1 == null) return l2;
        if (l2 == null) return l1;

        if (l1.val < l2.val) {
            l1.next = mergeTwoLists(l1.next, l2);
            return l1;
        } else {
            l2.next = mergeTwoLists(l1, l2.next);
            return l2;
        }
    }

    public ListNode mergeKLists(ListNode[] lists) {
        if (lists.length == 0) return null;
        return divideAndConquer(lists, 0, lists.length - 1);
    }

    private ListNode divideAndConquer(ListNode[] lists, int left, int right) {
        if (left == right) return lists[left];

        int mid = left + (right - left) / 2;
        ListNode l1 = divideAndConquer(lists, left, mid);
        ListNode l2 = divideAndConquer(lists, mid + 1, right);
        return mergeTwoLists(l1, l2);
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0023_MergeKSortedLists_Approach3.java`](./Solution0023_MergeKSortedLists_Approach3.java)

```java
import java.util.*;

public class Solution0023_MergeKSortedLists_Approach3 {
    //  Solution using Min Heap
    //  Time Complexity:         O(n*log(k))
    //  Extra Space Complexity:  O(k)
    
    class Solution1 {
    
        public ListNode mergeKLists(ListNode[] lists) {
            if (lists == null || lists.length == 0) {
                return null;
            }
    
            PriorityQueue<ListNode> queue = new PriorityQueue<>((a, b) -> a.val - b.val);
            for (ListNode node : lists) {
                if (node != null) {
                    queue.offer(node);
                }
            }
    
            ListNode dummy = new ListNode(0);
            ListNode current = dummy;
    
            while (!queue.isEmpty()) {
                ListNode node = queue.poll();
                current.next = node;
                current = current.next;
    
                if (node.next != null) {
                    queue.offer(node.next);
                }
            }
    
            return dummy.next;
        }
    }
    
    //  Solution using Iterative Merge Sort
    //  Time Complexity:         O(n*log(k))
    //  Extra Space Complexity:  O(1)
    
    class Solution2 {
    
        public ListNode mergeKLists(ListNode[] lists) {
            int size = lists.length;
            int interval = 1;
    
            while (interval < size) {
                for (int i = 0; i < size - interval; i += 2 * interval) {
                    lists[i] = merge(lists[i], lists[i + interval]);
                }
    
                interval *= 2;
            }
    
            return size > 0 ? lists[0] : null;
        }
    
        private ListNode merge(ListNode l1, ListNode l2) {
            ListNode dummy = new ListNode(0);
            ListNode curr = dummy;
    
            while (l1 != null && l2 != null) {
                if (l1.val <= l2.val) {
                    curr.next = l1;
                    l1 = l1.next;
                } else {
                    curr.next = l2;
                    l2 = l2.next;
                }
    
                curr = curr.next;
            }
    
            if (l1 != null) {
                curr.next = l1;
            } else {
                curr.next = l2;
            }
    
            return dummy.next;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0023_MergeKSortedLists_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0023_merge_k_sorted_lists/java/Solution0023_MergeKSortedLists_Approach1Test.java)
- [`Solution0023_MergeKSortedLists_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0023_merge_k_sorted_lists/java/Solution0023_MergeKSortedLists_Approach2Test.java)
- [`Solution0023_MergeKSortedLists_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0023_merge_k_sorted_lists/java/Solution0023_MergeKSortedLists_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
