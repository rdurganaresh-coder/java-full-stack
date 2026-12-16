<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #25 — Reverse Nodes in k-Group

### *Linked Lists · Linked List, Recursion*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#25** | 🔴 Hard | Linked List, Recursion | [`Solution0025_ReverseNodesInKGroup_Approach1.java`](./Solution0025_ReverseNodesInKGroup_Approach1.java) · [`Solution0025_ReverseNodesInKGroup_Approach2.java`](./Solution0025_ReverseNodesInKGroup_Approach2.java) · [`Solution0025_ReverseNodesInKGroup_Approach3.java`](./Solution0025_ReverseNodesInKGroup_Approach3.java) | [Open Problem](https://leetcode.com/problems/reverse-nodes-in-k-group/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the `head` of a linked list, reverse the nodes of the list `k` at a time, and return _the modified list_.

`k` is a positive integer and is less than or equal to the length of the linked list. If the number of nodes is not a multiple of `k` then left-out nodes, in the end, should remain as it is.

You may not alter the values in the list's nodes, only nodes themselves may be changed.

**Example 1:**

![](./images/lc_0025_reverse_nodes_in_k_group_img1.jpg)
    
    
    **Input:** head = [1,2,3,4,5], k = 2
    **Output:** [2,1,4,3,5]
    

**Example 2:**

![](./images/lc_0025_reverse_nodes_in_k_group_img2.jpg)
    
    
    **Input:** head = [1,2,3,4,5], k = 3
    **Output:** [3,2,1,4,5]
    

**Constraints:**

  * The number of nodes in the list is `n`.
  * `1 <= k <= n <= 5000`
  * `0 <= Node.val <= 1000`



**Follow-up:** Can you solve the problem in `O(1)` extra memory space?

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Recursive pattern + Bonus coding with iterative pattern — [`Solution0025_ReverseNodesInKGroup_Approach1.java`](./Solution0025_ReverseNodesInKGroup_Approach1.java)

#### 📝 Explanation

**Intuition**

**Solution Video**

**[⭐️ Reverse Nodes in K-Group video is available from here](https://youtu.be/q6FrF7TLMJM)**

Thank you for your support!

---

**Approach**

This problem is actually not that difficult. We need to reverse every k nodes each time. So, what we need to realize here is that we need to know the node that is k steps ahead from the current node each time. The nodes from the current node up to the node right before the k-th node ahead will be the target nodes for this reversal.

For example,

The first target nodes we should reverse are 1 and 2.

---

If you don't know how to reverse linked list, check this video. This is an algorithm you should know for linked list problems.

**[⭐️ 206. Reverse Linked List video is available from here](https://youtu.be/9TsQmdRAxT8)**

---

After we reverse 1 and 2

Then head next(= head.next) should be reversed next k-group which are 3 and 4. In Python

Next head should be tail.

After reverse 3 and 4.

Then next "head.next" should be tail which is 5 only. But in this case one node is not enough to create k-group. That's why we return 5 itself and connect it after node 3.

Then we return 4 → 3 → 5 and connect them after 1. In the end

---

How I Studied LeetCode as a Beginner (That Actually Worked)
**[⭐️ How to Use LeetCode Effectively video is available from here](https://youtu.be/bU_dXCOWHls)**

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(n / k)$$ or $$O(n)$$
    - The algorithm is recursive: each recursive call processes k nodes. There will be approximately `n / k` recursive calls on the call stack at the deepest point.
    - This is `O(n)` in the worst case (when k = 1), but in practice often better.

**Bonus Coding**

This is iterative pattern. Time is O(n) but space is O(1). I hope you understand this if you understand the first solution.

---

Thank you for reading my post.

**Other LinkedList question video**

**[⭐️ Palindrome Linked List video is available from here](https://youtu.be/X6VjvRSC0-E)**

_Explanation source: [original post](https://leetcode.com/problems/reverse-nodes-in-k-group/solutions/6896538/)_

```java
import java.util.*;

public class Solution0025_ReverseNodesInKGroup_Approach1 {
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null) return null;

        ListNode tail = head;
        for (int i = 0; i < k; i++) {
            if (tail == null) return head;
            tail = tail.next;
        }

        ListNode newHead = reverse(head, tail);
        head.next = reverseKGroup(tail, k);
        return newHead;
    }

    private ListNode reverse(ListNode cur, ListNode end) {
        ListNode prev = null;
        while (cur != end) {
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        return prev;
    }
}
```

### 💡 Approach 2: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0025_ReverseNodesInKGroup_Approach2.java`](./Solution0025_ReverseNodesInKGroup_Approach2.java)

#### 📝 Explanation

**Intuition**

1. Reverse a segment of \( k \) nodes at a time:
   - This can be done iteratively by adjusting the `next` pointers within each group.
2. Handle edge cases:
   - If there are fewer than \( k \) nodes remaining, skip reversing for that segment.
3. Ensure the list is correctly reconnected after each segment is reversed.

---

**Algorithm**

**Steps**

1. **Initialize Pointers**:
   - Use a dummy node to simplify the process of modifying the head.
   - Use `prev` to track the node before the current segment and `curr` to point to the head of the current segment.

2. **Count Nodes**:
   - Traverse the list to count the total number of nodes.

3. **Iteratively Reverse \( k \)-Node Groups**:
   - While there are at least \( k \) nodes remaining:
     1. Identify the next \( k \)-node segment.
     2. Reverse the segment iteratively by adjusting `next` pointers.
     3. Reconnect the reversed segment with the rest of the list.
     4. Move `prev` and `curr` to the next segment.

4. **Handle Remaining Nodes**:
   - If fewer than \( k \) nodes are left, keep them as is.

5. **Return the New Head**:
   - The new head of the list is `dummy->next`.

---

**Complexity**

- **Time Complexity**: \( O(n) \)
  - Each node is processed at most twice: once for counting and once for reversing.
- **Space Complexity**: \( O(1) \)
  - The solution uses only pointers and does not require additional space.

---

**Implementation** Bru**

**C++**

---

**Java**

---

**Python 3**

---

**Examples**

**Example 1**

- **Input**: `head = [1,2,3,4,5], k = 2`
- **Process**:
  - Reverse `[1,2]` → `[2,1]`
  - Reverse `[3,4]` → `[4,3]`
  - Remaining `[5]` remains unchanged.
- **Output**: `[2,1,4,3,5]`

**Example 2**

- **Input**: `head = [1,2,3,4,5], k = 3`
- **Process**:
  - Reverse `[1,2,3]` → `[3,2,1]`
  - Remaining `[4,5]` remains unchanged.
- **Output**: `[3,2,1,4,5]`

_Explanation source: [original post](https://leetcode.com/problems/reverse-nodes-in-k-group/solutions/6073691/)_

```java
import java.util.*;

public class Solution0025_ReverseNodesInKGroup_Approach2 {
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k == 1) return head;

        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy, curr = head;

        // Count the number of nodes in the list
        int count = 0;
        while (curr != null) {
            count++;
            curr = curr.next;
        }

        // Reverse k nodes at a time
        while (count >= k) {
            curr = prev.next;
            ListNode next = curr.next;

            // Reverse k nodes
            for (int i = 1; i < k; i++) {
                curr.next = next.next;
                next.next = prev.next;
                prev.next = next;
                next = curr.next;
            }

            prev = curr;
            count -= k;
        }

        return dummy.next;
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution0025_ReverseNodesInKGroup_Approach3.java`](./Solution0025_ReverseNodesInKGroup_Approach3.java)

```java
import java.util.*;

public class Solution0025_ReverseNodesInKGroup_Approach3 {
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
    
    //This recursive approach is super intuitive taken from leetcode discuss.
    
    // Time Complexity: O(n)
    // Extra Space Complexity: O(n)
    
    class Solution1 {
    
        public ListNode reverseKGroup(ListNode head, int k) {
            ListNode cur = head;
            int count = 0;
            while (cur != null && count != k) {
                cur = cur.next;
                count++;
            }
            if (count == k) {
                cur = reverseKGroup(cur, k);
                while (count-- > 0) {
                    ListNode temp = head.next;
                    head.next = cur;
                    cur = head;
                    head = temp;
                }
                head = cur;
            }
            return head;
        }
    }
    
    // An iterative approach
    
    // Time Complexity: O(n)
    // Extra Space Complexity: O(1)
    
    class Solution2 {
    
        public ListNode reverseKGroup(ListNode head, int k) {
            ListNode dummy = new ListNode(0, head);
            ListNode curr = head;
            ListNode prev = dummy;
            ListNode temp = null;
    
            int count = k;
    
            while (curr != null) {
                if (count > 1) {
                    temp = prev.next;
                    prev.next = curr.next;
                    curr.next = curr.next.next;
                    prev.next.next = temp;
    
                    count--;
                } else {
                    prev = curr;
                    curr = curr.next;
    
                    ListNode end = curr;
    
                    for (int i = 0; i < k; ++i) {
                        if (end == null) {
                            return dummy.next;
                        }
                        end = end.next;
                    }
                    count = k;
                }
            }
    
            return dummy.next;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0025_ReverseNodesInKGroup_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0025_reverse_nodes_in_k_group/java/Solution0025_ReverseNodesInKGroup_Approach1Test.java)
- [`Solution0025_ReverseNodesInKGroup_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0025_reverse_nodes_in_k_group/java/Solution0025_ReverseNodesInKGroup_Approach2Test.java)
- [`Solution0025_ReverseNodesInKGroup_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0025_reverse_nodes_in_k_group/java/Solution0025_ReverseNodesInKGroup_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
