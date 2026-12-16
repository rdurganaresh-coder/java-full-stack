<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #2807 — Insert Greatest Common Divisors in Linked List

### *Linked Lists · Linked List, Math, Number Theory*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2807** | 🟡 Medium | Linked List, Math, Number Theory | [`Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach1.java`](./Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach1.java) · [`Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach2.java`](./Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach2.java) | [Open Problem](https://leetcode.com/problems/insert-greatest-common-divisors-in-linked-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the head of a linked list `head`, in which each node contains an integer value.

Between every pair of adjacent nodes, insert a new node with a value equal to the **greatest common divisor** of them.

Return _the linked list after insertion_.

The **greatest common divisor** of two numbers is the largest positive integer that evenly divides both numbers.

**Example 1:**

![](./images/lc_2807_insert_greatest_common_divisors_in_linked_list_img1.png)
    
    
    **Input:** head = [18,6,10,3]
    **Output:** [18,6,6,2,10,1,3]
    **Explanation:** The 1^st diagram denotes the initial linked list and the 2^nd diagram denotes the linked list after inserting the new nodes (nodes in blue are the inserted nodes).
    - We insert the greatest common divisor of 18 and 6 = 6 between the 1^st and the 2^nd nodes.
    - We insert the greatest common divisor of 6 and 10 = 2 between the 2^nd and the 3^rd nodes.
    - We insert the greatest common divisor of 10 and 3 = 1 between the 3^rd and the 4^th nodes.
    There are no more adjacent nodes, so we return the linked list.
    

**Example 2:**

![](./images/lc_2807_insert_greatest_common_divisors_in_linked_list_img2.png)
    
    
    **Input:** head = [7]
    **Output:** [7]
    **Explanation:** The 1^st diagram denotes the initial linked list and the 2^nd diagram denotes the linked list after inserting the new nodes.
    There are no pairs of adjacent nodes, so we return the initial linked list.
    

**Constraints:**

  * The number of nodes in the list is in the range `[1, 5000]`.
  * `1 <= Node.val <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach1.java`](./Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach1.java)

```java
import java.util.*;

public class Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach1 {

    public ListNode insertGreatestCommonDivisors(ListNode head) {
        // If the list contains only one node, return the head as no insertion is needed
        if (head.next == null) return head;

        // Initialize pointers to traverse the list
        ListNode node1 = head;
        ListNode node2 = head.next;

        // Traverse the linked list
        while (node2 != null) {
            int gcdValue = calculateGCD(node1.val, node2.val);
            ListNode gcdNode = new ListNode(gcdValue);

            // Insert the GCD node between node1 and node2
            node1.next = gcdNode;
            gcdNode.next = node2;

            // Move to the next pair of nodes
            node1 = node2;
            node2 = node2.next;
        }

        return head;
    }

    // Helper method to calculate the greatest common divisor using the Euclidean algorithm
    private int calculateGCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
```

### 💡 Approach 2: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach2.java`](./Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach2.java)

#### 📝 Explanation

**Intuition**

Looking at this problem, I need to insert nodes between every pair of adjacent nodes, where each new node contains the GCD of the pair. I'll traverse the list, calculate GCDs for adjacent pairs, and insert new nodes. The tricky part is managing pointers correctly so I don't lose track of the list structure.

**Approach**

I'm using helper functions for cleaner code:
1. Define `insert_after(prev, new_val)` helper:
   - Create a new node with the given value
   - Insert it between prev and prev.next by adjusting pointers
   - new_node.next points to prev.next
   - prev.next points to new_node
2. Define `iterl(head)` to traverse and insert:
   - Start with curr pointing to head
   - While curr and curr.next exist (need pairs):
     * Calculate GCD of curr.val and curr.next.val using math.gcd
     * Insert new node with GCD value after curr
     * Move curr two steps forward (curr.next.next) to skip the newly inserted node
3. Call iterl(head) to perform all insertions
4. Return the modified head

Moving by two nodes after each insertion ensures we process original pairs, not newly inserted nodes.

**Complexity**

- Time complexity: $$O(n \cdot \log(\min(a, b)))$$
  where n is the number of nodes and a, b are typical node values. We visit n-1 pairs, and each GCD calculation takes O(log(min(a,b))) time.

- Space complexity: $$O(n)$$
  We create n-1 new nodes to insert between the original n nodes, resulting in approximately 2n-1 total nodes.

_Explanation source: [original post](https://leetcode.com/problems/insert-greatest-common-divisors-in-linked-list/solutions/7454982/)_

```java
import java.util.*;

public class Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach2 {
    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    public ListNode insertGreatestCommonDivisors(ListNode head) {
        ListNode curr = head;

        while (curr != null && curr.next != null) {
            int g = gcd(curr.val, curr.next.val);
            ListNode node = new ListNode(g, curr.next);
            curr.next = node;
            curr = node.next;
        }
        return head;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_2807_insert_greatest_common_divisors_in_linked_list/java/Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach1Test.java)
- [`Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_2807_insert_greatest_common_divisors_in_linked_list/java/Solution2807_InsertGreatestCommonDivisorsInLinkedList_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
