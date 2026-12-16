<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #2816 — Double a Number Represented as a Linked List

### *Linked Lists · Linked List, Math, Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2816** | 🟡 Medium | Linked List, Math, Stack | [`Solution2816_DoubleANumberRepresentedAsALinkedList_Approach1.java`](./Solution2816_DoubleANumberRepresentedAsALinkedList_Approach1.java) · [`Solution2816_DoubleANumberRepresentedAsALinkedList_Approach2.java`](./Solution2816_DoubleANumberRepresentedAsALinkedList_Approach2.java) · [`Solution2816_DoubleANumberRepresentedAsALinkedList_Approach3.java`](./Solution2816_DoubleANumberRepresentedAsALinkedList_Approach3.java) | [Open Problem](https://leetcode.com/problems/double-a-number-represented-as-a-linked-list/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given the `head` of a **non-empty** linked list representing a non-negative integer without leading zeroes.

Return _the_`head` _of the linked list after**doubling** it_.

**Example 1:**

![](./images/lc_2816_double_a_number_represented_as_a_linked_list_img1.png)
    
    
    **Input:** head = [1,8,9]
    **Output:** [3,7,8]
    **Explanation:** The figure above corresponds to the given linked list which represents the number 189. Hence, the returned linked list represents the number 189 * 2 = 378.
    

**Example 2:**

![](./images/lc_2816_double_a_number_represented_as_a_linked_list_img2.png)
    
    
    **Input:** head = [9,9,9]
    **Output:** [1,9,9,8]
    **Explanation:** The figure above corresponds to the given linked list which represents the number 999. Hence, the returned linked list reprersents the number 999 * 2 = 1998. 
    

**Constraints:**

  * The number of nodes in the list is in the range `[1, 10^4]`
  * `0 <= Node.val <= 9`
  * The input is generated such that the list represents a number that does not have leading zeros, except the number `0` itself.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2816_DoubleANumberRepresentedAsALinkedList_Approach1.java`](./Solution2816_DoubleANumberRepresentedAsALinkedList_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

We double the value of every node,
If `node.next.val > 4`,
there will be carry from `node.next`.
<br>

**Explanation**

Iterate every node,
double the value `node.val = (node.val * 2) % 10`,
and check if there is a carry from `node.next`.
<br>

**Complexity**

Time `O(n)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/double-a-number-represented-as-a-linked-list/solutions/3901771/)_

```java
import java.util.*;

public class Solution2816_DoubleANumberRepresentedAsALinkedList_Approach1 {
    public ListNode doubleIt(ListNode head) {
        // Reverse the linked list
        ListNode reversedList = reverseList(head);
        // Initialize variables to track carry and previous node
        int carry = 0;
        ListNode current = reversedList, previous = null;

        // Traverse the reversed linked list
        while (current != null) {
            // Calculate the new value for the current node
            int newValue = current.val * 2 + carry;
            // Update the current node's value
            current.val = newValue % 10;
            // Update carry for the next iteration
            if (newValue > 9) {
                carry = 1;
            } else {
                carry = 0;
            }
            // Move to the next node
            previous = current;
            current = current.next;
        }

        // If there's a carry after the loop, add an extra node
        if (carry != 0) {
            ListNode extraNode = new ListNode(carry);
            previous.next = extraNode;
        }

        // Reverse the list again to get the original order
        ListNode result = reverseList(reversedList);

        return result;
    }

    // Method to reverse the linked list
    public ListNode reverseList(ListNode node) {
        ListNode previous = null, current = node, nextNode;

        // Traverse the original linked list
        while (current != null) {
            // Store the next node
            nextNode = current.next;
            // Reverse the link
            current.next = previous;
            // Move to the next nodes
            previous = current;
            current = nextNode;
        }
        // Previous becomes the new head of the reversed list
        return previous;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2816_DoubleANumberRepresentedAsALinkedList_Approach2.java`](./Solution2816_DoubleANumberRepresentedAsALinkedList_Approach2.java)

```java
import java.util.*;

public class Solution2816_DoubleANumberRepresentedAsALinkedList_Approach2 {
    public ListNode doubleIt(ListNode head) {
        // Initialize a stack to store the values of the linked list
        Stack<Integer> values = new Stack<>();
        int val = 0;

        // Traverse the linked list and push its values onto the stack
        while (head != null) {
            values.push(head.val);
            head = head.next;
        }

        ListNode newTail = null;

        // Iterate over the stack of values and the carryover
        while (!values.isEmpty() || val != 0) {
            // Create a new ListNode with value 0 and the previous tail as its next node
            newTail = new ListNode(0, newTail);

            // Calculate the new value for the current node
            // by doubling the last digit, adding carry, and getting the remainder
            if (!values.isEmpty()) {
                val += values.pop() * 2;
            }
            newTail.val = val % 10;
            val /= 10;
        }

        // Return the tail of the new linked list
        return newTail;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2816_DoubleANumberRepresentedAsALinkedList_Approach3.java`](./Solution2816_DoubleANumberRepresentedAsALinkedList_Approach3.java)

```java
import java.util.*;

public class Solution2816_DoubleANumberRepresentedAsALinkedList_Approach3 {
    // To compute twice the value of each node's value and propagate carry
    public int twiceOfVal(ListNode head) {
        // Base case: if head is null, return 0
        if (head == null) return 0;
        
        // Double the value of current node and add the result of next nodes
        int doubledValue = head.val * 2 + twiceOfVal(head.next);
        
        // Update current node's value with the units digit of the result
        head.val = doubledValue % 10;
        
        // Return the carry (tens digit of the result)
        return doubledValue / 10;
    }
    
    public ListNode doubleIt(ListNode head) {
        int carry = twiceOfVal(head);
        
        // If there's a carry, insert a new node at the beginning with the carry value
        if (carry != 0) {
            head = new ListNode(carry, head);
        }
        
        return head;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2816_DoubleANumberRepresentedAsALinkedList_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_2816_double_a_number_represented_as_a_linked_list/java/Solution2816_DoubleANumberRepresentedAsALinkedList_Approach1Test.java)
- [`Solution2816_DoubleANumberRepresentedAsALinkedList_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_2816_double_a_number_represented_as_a_linked_list/java/Solution2816_DoubleANumberRepresentedAsALinkedList_Approach2Test.java)
- [`Solution2816_DoubleANumberRepresentedAsALinkedList_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_2816_double_a_number_represented_as_a_linked_list/java/Solution2816_DoubleANumberRepresentedAsALinkedList_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
