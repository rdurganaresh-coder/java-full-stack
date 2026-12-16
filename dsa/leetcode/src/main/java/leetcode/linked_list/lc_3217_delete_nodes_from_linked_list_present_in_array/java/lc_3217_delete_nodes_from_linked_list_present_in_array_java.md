<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #3217 — Delete Nodes From Linked List Present in Array

### *Linked Lists · Array, Hash Table, Linked List*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3217** | 🟡 Medium | Array, Hash Table, Linked List | [`Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach1.java`](./Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach1.java) · [`Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach2.java`](./Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach2.java) · [`Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach3.java`](./Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/delete-nodes-from-linked-list-present-in-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `nums` and the `head` of a linked list. Return the `head` of the modified linked list after **removing** all nodes from the linked list that have a value that exists in `nums`.

**Example 1:**

**Input:** nums = [1,2,3], head = [1,2,3,4,5]

**Output:** [4,5]

**Explanation:**

**![](./images/lc_3217_delete_nodes_from_linked_list_present_in_array_img1.png)**

Remove the nodes with values 1, 2, and 3.

**Example 2:**

**Input:** nums = [1], head = [1,2,1,2,1,2]

**Output:** [2,2,2]

**Explanation:**

![](./images/lc_3217_delete_nodes_from_linked_list_present_in_array_img2.png)

Remove the nodes with value 1.

**Example 3:**

**Input:** nums = [5], head = [1,2,3,4]

**Output:** [1,2,3,4]

**Explanation:**

**![](./images/lc_3217_delete_nodes_from_linked_list_present_in_array_img3.png)**

No node has value 5.

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`
  * All elements in `nums` are unique.
  * The number of nodes in the given list is in the range `[1, 10^5]`.
  * `1 <= Node.val <= 10^5`
  * The input is generated such that there is at least one node in the linked list that has a value not present in `nums`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach1.java`](./Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach1.java)

```java
import java.util.*;

public class Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach1 {

    public ListNode modifiedList(int[] nums, ListNode head) {
        // Create a HashSet for efficient lookup of values in nums
        Set<Integer> valuesToRemove = new HashSet<>();
        for (int num : nums) {
            valuesToRemove.add(num);
        }

        // Handle the case where the head node needs to be removed
        while (head != null && valuesToRemove.contains(head.val)) {
            head = head.next;
        }

        // If the list is empty after removing head nodes, return null
        if (head == null) {
            return null;
        }

        // Iterate through the list, removing nodes with values in the set
        ListNode current = head;
        while (current.next != null) {
            if (valuesToRemove.contains(current.next.val)) {
                // Skip the next node by updating the pointer
                current.next = current.next.next;
            } else {
                // Move to the next node
                current = current.next;
            }
        }

        return head;
    }
}
```

### 💡 Approach 2: ✅ Using Hashing [C++/Python/Java] — [`Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach2.java`](./Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach2.java)

#### 📝 Explanation

**🚀 Using Hashing**

- We need to remove the nodes having values existing in `nums` from the linked list `head`.
- The **brute force** approach here would be a $O(n^2)$ double loop traversal where we **remove each node one by one**.
- The optimal approach here is to use a hashtable and store the values of `nums` so that we can access them in $$O(1)$$ time.
- We then traverse through the list and simply follow the logic below:
- There are 2 cases here:

**1️⃣ Case 1 : The starting nodes of the head are in nums**

- What if the `head` is in `nums`? or the first `x` nodes starting from `head` are in `nums`?
- In this case, we simply update our `head` (start of the linked list) by traversing upto the first element which is not in `nums`.

---
**2️⃣ Case 2 : The next node is in the map**

- If the next node is in the map, like let's say for the below linked list : `B` is in `nums`, then we simply point `A` towards `C`.
- This is also true for `B` being any number of nodes `> 1`, we simply **skip those nodes** till we either **reach the end** of the list or the **first node** which is not present in `nums`.

- 🕒 **Time Complexity :**
    - Let `n` be the number of nodes in the linked list, and `k` be the size of `nums`.
    - Building the hashtable `mpp` takes $O(k)$ time.
    - In the nested while loop, its the same as one pass but skipping some elements while traversing (each node is visited atmost once), which still keeps the complexity to $O(n)$, as its the same as simply traversing once.
    - So the final time complexity comes to $O(n + k)$.
---

**💻 Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/delete-nodes-from-linked-list-present-in-array/solutions/7317173/)_

```java
import java.util.*;

public class Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach2 {
    public ListNode modifiedList(int[] nums, ListNode head) {
        java.util.HashSet<Integer> mpp = new java.util.HashSet<>();
        for (int x : nums) mpp.add(x);
        while (head != null && mpp.contains(head.val)) head = head.next;
        ListNode curr = head;
        while (curr != null && curr.next != null) {
            while (curr.next != null && mpp.contains(curr.next.val)) {
                curr.next = curr.next.next;
            }
            curr = curr.next;
        }
        return head;
    }
}
```

### 💡 Approach 3: Bitset+loop vs recursion|C,C++,Java,Py3|beats 100% — [`Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach3.java`](./Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Done long ago. But the old solution with considering **to remove memory leaks can no more pass the testcases**. In this days, Leetcode has added some mechanism forcing to free the memory which causes conflicts. **Even the Leetcode editorial's C++ solution cannot pass the testcases.**

So just use the easy versions which can pass.
Provided 2 versions: iteration & recursion
Implemented languages: C++, Python, Java, C
**Approach**

<!-- Describe your approach to solving the problem. -->
Let 's consider the iterative one:
1. Declare `bitset<100001> hasN=0`
2. Set all `hasN[x]=1` for x in nums
3. Declare `ListNode dummy(0, head)`; the dummy node makes forward list easier in the most cases.
4. Declare `ListNode* prev=&dummy`
5. Proceed the loop:

6. `dummy.next` is the answer
7. It's to notice the codes containing `delete tmp` can not pass the testcases; all codes presented here are easier versions.
8. Add a Pythod code which uses `set`
9. Add a Java code using boolean array.
10. Add a code code
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(|head|+|nums|+10^5)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
iteration: $O(10^5)$
recursion: $O(|head|+10^5)$
**Code C++ loop+bitset 0ms**

**Recursion 12ms**

**Classical Leetcode question [19. Remove Nth Node From End of List](https://leetcode.com/problems/remove-nth-node-from-end-of-list/solutions/4813267/fast-slow-pointers-care-with-memory-leaks-0ms-beats-100/), the code without memory leaks still passes all testcases!!!**

[Please turn on English subtitles if necessary]
**Python code |Java Code 5ms|C code 3ms**

_Explanation source: [original post](https://leetcode.com/problems/delete-nodes-from-linked-list-present-in-array/solutions/7317177/)_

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
public class Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach3 {
    public ListNode modifiedList(int[] nums, ListNode head) {
        boolean[] hasN=new boolean[100001];
        for(int x: nums) hasN[x]=true;
        ListNode dummy=new ListNode(0, head);
        ListNode prev=dummy;
        for(ListNode curr=head; curr!=null; curr=curr.next){
            if (hasN[curr.val]) 
                prev.next=curr.next;
            else 
                prev=prev.next;
        }
        return dummy.next;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_3217_delete_nodes_from_linked_list_present_in_array/java/Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach1Test.java)
- [`Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_3217_delete_nodes_from_linked_list_present_in_array/java/Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach2Test.java)
- [`Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_3217_delete_nodes_from_linked_list_present_in_array/java/Solution3217_DeleteNodesFromLinkedListPresentInArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
