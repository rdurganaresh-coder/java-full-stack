<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #445 — Add Two Numbers II

### *Linked Lists · Linked List, Math, Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#445** | 🟡 Medium | Linked List, Math, Stack | [`Solution0445_AddTwoNumbersIi_Approach1.java`](./Solution0445_AddTwoNumbersIi_Approach1.java) · [`Solution0445_AddTwoNumbersIi_Approach2.java`](./Solution0445_AddTwoNumbersIi_Approach2.java) · [`Solution0445_AddTwoNumbersIi_Approach3.java`](./Solution0445_AddTwoNumbersIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/add-two-numbers-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two **non-empty** linked lists representing two non-negative integers. The most significant digit comes first and each of their nodes contains a single digit. Add the two numbers and return the sum as a linked list.

You may assume the two numbers do not contain any leading zero, except the number 0 itself.

**Example 1:**

![](./images/lc_0445_add_two_numbers_ii_img1.jpg)
    
    
    **Input:** l1 = [7,2,4,3], l2 = [5,6,4]
    **Output:** [7,8,0,7]
    

**Example 2:**
    
    
    **Input:** l1 = [2,4,3], l2 = [5,6,4]
    **Output:** [8,0,7]
    

**Example 3:**
    
    
    **Input:** l1 = [0], l2 = [0]
    **Output:** [0]
    

**Constraints:**

  * The number of nodes in each linked list is in the range `[1, 100]`.
  * `0 <= Node.val <= 9`
  * It is guaranteed that the list represents a number that does not have leading zeros.



**Follow up:** Could you solve it without reversing the input lists?

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0445_AddTwoNumbersIi_Approach1.java`](./Solution0445_AddTwoNumbersIi_Approach1.java)

```java
import java.util.*;

public class Solution0445_AddTwoNumbersIi_Approach1 {
    public ListNode reverseList(ListNode head) {
        ListNode prev = null, temp;
        while (head != null) {
            // Keep the next node
            temp = head.next;
            // Reverse the link
            head.next = prev;
            // Update the previous node and the current node.
            prev = head;
            head = temp;    
        }    
        return prev;
    }

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode r1 = reverseList(l1);
        ListNode r2 = reverseList(l2);
        
        int totalSum = 0, carry = 0;
        ListNode ans = new ListNode();
        while (r1 != null || r2 != null) {
            if (r1 != null) {
                totalSum += r1.val;
                r1 = r1.next;
            }
            if (r2 != null) {
                totalSum += r2.val;
                r2 = r2.next;
            }
            
            ans.val = totalSum % 10;
            carry = totalSum / 10;
            ListNode head = new ListNode(carry);
            head.next = ans;
            ans = head;
            totalSum = carry;
        }

        return carry == 0 ? ans.next: ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0445_AddTwoNumbersIi_Approach2.java`](./Solution0445_AddTwoNumbersIi_Approach2.java)

```java
import java.util.*;

public class Solution0445_AddTwoNumbersIi_Approach2 {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        Stack<Integer> s1 = new Stack<Integer>();
        Stack<Integer> s2 = new Stack<Integer>();
        
        while(l1 != null) {
            s1.push(l1.val);
            l1 = l1.next;
        };
        while(l2 != null) {
            s2.push(l2.val);
            l2 = l2.next;
        }
        
        int totalSum = 0, carry = 0;
        ListNode ans = new ListNode();
        while (!s1.empty() || !s2.empty()) {
            if (!s1.empty()) {
                totalSum += s1.pop();
            }
            if (!s2.empty()) {
                totalSum += s2.pop();
            }
            
            ans.val = totalSum % 10;
            carry = totalSum / 10;
            ListNode head = new ListNode(carry);
            head.next = ans;
            ans = head;
            totalSum = carry;
        }

        return carry == 0 ? ans.next: ans;
    }
}
```

### 💡 Approach 3: ✅ 🔥 0 ms Runtime Beats 100% User confirm 🔥|| Step By Steps Solution ✅ ||  Beginner Friendly  ✅ | — [`Solution0445_AddTwoNumbersIi_Approach3.java`](./Solution0445_AddTwoNumbersIi_Approach3.java)

#### 📝 Explanation

**Intuition**

Instead of using stacks to reverse the order of digits for addition, we calculate the length of both lists and align their digits using recursion. This ensures the most significant digits are handled first, and the carry is propagated naturally through recursion.

---

**Approach**

1. **Recursive Digit Alignment**:
   - Calculate the lengths of both linked lists.
   - Recursively process the lists to align digits, starting from the most significant digit.
2. **Addition from Most Significant to Least Significant**:
   - Handle addition for the aligned digits.
   - Propagate the carry during the recursion's backtracking phase.
3. **Handle Carry After Recursion**:
   - If there’s a carry after all digits are processed, prepend a new node.

This approach avoids reversing the lists, making it unique and efficient while maintaining readability.

---

**Steps**

1. **Find Lengths**:
   - Traverse both linked lists to determine their lengths.
2. **Recursive Addition**:
   - Start from the most significant digits by aligning the longer list with the shorter one using padding.
   - Recursively add the corresponding nodes, propagating the carry during the return phase.
3. **Construct Result**:
   - Use recursion to construct the result in reverse order as recursion unwinds.
4. **Prepend Carry**:
   - If the final carry is non-zero, prepend it to the result.

---

**Time Complexity**

- **Time Complexity**: \(O(m + n)\), where \(m\) and \(n\) are the lengths of the two lists.
- **Space Complexity**: \(O(\max(m, n))\) for recursion stack.

---

**Code Implementations**

**Python Implementation**

---

**Java Implementation**

---

**C++ Implementation**

---

_Explanation source: [original post](https://leetcode.com/problems/add-two-numbers-ii/solutions/6066144/)_

```java
import java.util.*;

public class Solution0445_AddTwoNumbersIi_Approach3 {
 private int getLength(ListNode node) {
  int length = 0;
  while (node != null) {
   length++;
   node = node.next;
  }
  return length;
 }
 private ListNode addLists(ListNode l1, ListNode l2, int[] carry) {
  if (l1 == null) return null;
  ListNode nextNode = addLists(l1.next, l2.next, carry);
  int total = l1.val + l2.val + carry[0];
  carry[0] = total / 10;
  return new ListNode(total % 10, nextNode);
 }
 public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
  int len1 = getLength(l1);
  int len2 = getLength(l2);
  while (len1 < len2) {
   l1 = new ListNode(0, l1);
   len1++;
  }
  while (len2 < len1) {
   l2 = new ListNode(0, l2);
   len2++;
  }
  int[] carry = new int[1];
  ListNode result = addLists(l1, l2, carry);
  if (carry[0] > 0) {
   result = new ListNode(carry[0], result);
  }
  return result;
 }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0445_AddTwoNumbersIi_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0445_add_two_numbers_ii/java/Solution0445_AddTwoNumbersIi_Approach1Test.java)
- [`Solution0445_AddTwoNumbersIi_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0445_add_two_numbers_ii/java/Solution0445_AddTwoNumbersIi_Approach2Test.java)
- [`Solution0445_AddTwoNumbersIi_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_0445_add_two_numbers_ii/java/Solution0445_AddTwoNumbersIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
