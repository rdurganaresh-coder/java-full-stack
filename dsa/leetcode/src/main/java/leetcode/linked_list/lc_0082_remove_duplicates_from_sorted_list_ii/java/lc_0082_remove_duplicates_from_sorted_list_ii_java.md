<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #82 — Remove Duplicates from Sorted List II

### *Linked Lists · Linked List, Two Pointers*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#82** | 🟡 Medium | Linked List, Two Pointers | [`Solution0082_RemoveDuplicatesFromSortedListIi_Approach1.java`](./Solution0082_RemoveDuplicatesFromSortedListIi_Approach1.java) · [`Solution0082_RemoveDuplicatesFromSortedListIi_Approach2.java`](./Solution0082_RemoveDuplicatesFromSortedListIi_Approach2.java) · [`Solution0082_RemoveDuplicatesFromSortedListIi_Approach3.java`](./Solution0082_RemoveDuplicatesFromSortedListIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `head` of a **sorted** linked list.

Delete all nodes that have **duplicate** numbers, leaving only **distinct** numbers from the original list.

Return the linked list **sorted** as well.

**Example 1:**

![](./images/lc_0082_remove_duplicates_from_sorted_list_ii_img1.jpg)
    
    
    **Input:** head = [1,2,3,3,4,4,5]
    **Output:** [1,2,5]
    

**Example 2:**

![](./images/lc_0082_remove_duplicates_from_sorted_list_ii_img2.jpg)
    
    
    **Input:** head = [1,1,1,2,3]
    **Output:** [2,3]
    

**Constraints:**

  * The number of nodes in the list is in the range `[0, 300]`.
  * `-100 <= Node.val <= 100`
  * The list is guaranteed to be **sorted** in ascending order.

---

## ☕ Java Solutions

### 💡 Approach 1: [Beats 100% 🔥] | Easiest Explanation for Beginners 🚀 | Java, Python, C++, JavaScript — [`Solution0082_RemoveDuplicatesFromSortedListIi_Approach1.java`](./Solution0082_RemoveDuplicatesFromSortedListIi_Approach1.java)

#### 📝 Explanation

**💡 Intuition**

We want to **remove all duplicate nodes entirely** from a sorted linked list, keeping only nodes that appear exactly once. A dummy node helps us handle edge cases where duplicates occur at the start.

---

**🧠 Approach**

* Use a dummy node pointing to the head.
* Traverse the list using two pointers: `prev` (last confirmed unique node) and `cur` (current node being inspected).
* If `cur.val == cur.next.val`, skip all nodes with the same value.
* Otherwise, move `prev` forward.
* Return the list starting from `dummy.next`.

---

**⏱️ Complexity**

* **Time complexity:** $O(n)$
* **Space complexity:** $O(1)$

---

_Explanation source: [original post](https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/solutions/6801800/)_

```java
import java.util.*;

public class Solution0082_RemoveDuplicatesFromSortedListIi_Approach1 {
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null || head.next == null) return head;

        ListNode dummy = new ListNode(-1); // Dummy node to handle head removals
        dummy.next = head;
        ListNode prev = dummy;
        ListNode cur = head;

        while (cur != null && cur.next != null) {
            if (cur.val == cur.next.val) {
                // Skip all nodes with the same value
                while (cur.next != null && cur.val == cur.next.val) {
                    cur = cur.next;
                }
                prev.next = cur.next; // Remove duplicates
            } else {
                prev = prev.next; // Move to next distinct node
            }
            cur = cur.next;
        }

        return dummy.next;
    }
}
```

### 💡 Approach 2: simple solution — [`Solution0082_RemoveDuplicatesFromSortedListIi_Approach2.java`](./Solution0082_RemoveDuplicatesFromSortedListIi_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
We have to return the linked list which are not even repeated once.
the nodes which are repeated must be deleted.

**Approach**

<!-- Describe your approach to solving the problem. -->
SO our approach is quite simple we would be maintaining a prev node which is actually pointing before the head node.
This is because sometimes we could have the first node as the duplicate node so we maintain it.
Then we check from the initial one and check that if it is identical with the next node adjacent to it, if it is not then we simply point it to that node which means we are considering that into our final list.
If we found a identical one wih adjacent then untill we get the same number repeated we keep on moving the pointer to the node where the vaue is not equal to the previous one. In this way we remove the duplicates.
At last when we remove we link the dummy node to i as the next one making it ready for checking the next nodes.
This is our main logic:-

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/solutions/7002012/)_

```java
import java.util.*;

public class Solution0082_RemoveDuplicatesFromSortedListIi_Approach2 {
    public ListNode deleteDuplicates(ListNode head) {
        if(head==null||head.next==null)
        return head;
        ListNode prev = new ListNode(-1);
        ListNode dummy = prev;
        dummy.next=head;
        ListNode curr = head;
        while(curr!=null&&curr.next!=null)
        {
            if(curr.val==curr.next.val)
            {
                while(curr.next!=null&&curr.val==curr.next.val)
                {
                    curr=curr.next;
                }
                dummy.next=curr.next;
            }
            else
            {
                dummy=dummy.next;
            }
            curr=curr.next;
        }
        return prev.next;
    }
}
```

### 💡 Approach 3: 🧹 LeetCode 82: Remove Duplicates from Sorted List II (Brute → Optimal) | Cpp | Java | Python — [`Solution0082_RemoveDuplicatesFromSortedListIi_Approach3.java`](./Solution0082_RemoveDuplicatesFromSortedListIi_Approach3.java)

#### 📝 Explanation

**📂 Problem Statement**

Given the head of a **sorted** linked list, delete all nodes that have duplicate numbers, leaving only distinct numbers from the original list. Return the linked list sorted as well.

---

**🖊️ Examples**

**Example 1**

**Example 2**

---

**✅ Constraints**

* `0 <= Nodes in list <= 300`
* `-100 <= Node.val <= 100`
* List is **sorted in ascending order**

---

**💡 Brute Force Approach**

**💭 Idea**

* Traverse the list and **count frequency** of each value using a hashmap.
* Traverse again and **build a new list** with values that appeared **only once**.

**⏲️ Time and Space Complexity**

* **Time:** O(n)
* **Space:** O(n)

---

**⚡ Optimal Approach (In-place)**

**💭 Idea**

* Use a dummy node and **pointers** to skip duplicates in one pass.
* If `current.val == current.next.val`, skip all such nodes.

**⏲️ Time and Space Complexity**

* **Time:** O(n)
* **Space:** O(1)
---

_Explanation source: [original post](https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/solutions/6737975/)_

```java
import java.util.*;

public class Solution0082_RemoveDuplicatesFromSortedListIi_Approach3 {
    public ListNode deleteDuplicates(ListNode head) {
        Map<Integer, Integer> freq = new HashMap<>();
        ListNode curr = head;
        while (curr != null) {
            freq.put(curr.val, freq.getOrDefault(curr.val, 0) + 1);
            curr = curr.next;
        }

        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        curr = head;
        while (curr != null) {
            if (freq.get(curr.val) == 1) {
                tail.next = new ListNode(curr.val);
                tail = tail.next;
            }
            curr = curr.next;
        }
        return dummy.next;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0082_RemoveDuplicatesFromSortedListIi_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0082_remove_duplicates_from_sorted_list_ii/java/Solution0082_RemoveDuplicatesFromSortedListIi_Approach1Test.java)
- [`Solution0082_RemoveDuplicatesFromSortedListIi_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0082_remove_duplicates_from_sorted_list_ii/java/Solution0082_RemoveDuplicatesFromSortedListIi_Approach2Test.java)
- [`Solution0082_RemoveDuplicatesFromSortedListIi_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0082_remove_duplicates_from_sorted_list_ii/java/Solution0082_RemoveDuplicatesFromSortedListIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
