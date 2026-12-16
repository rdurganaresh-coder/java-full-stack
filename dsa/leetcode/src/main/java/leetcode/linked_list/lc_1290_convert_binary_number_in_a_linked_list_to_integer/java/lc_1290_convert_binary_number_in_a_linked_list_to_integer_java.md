<a id="top"></a>

[← Back to Linked Lists](../../README.md)

<div align="center">

# 🧩 #1290 — Convert Binary Number in a Linked List to Integer

### *Linked Lists · Linked List, Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1290** | 🟢 Easy | Linked List, Math | [`Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach1.java`](./Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach1.java) · [`Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach2.java`](./Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach2.java) · [`Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach3.java`](./Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach3.java) | [Open Problem](https://leetcode.com/problems/convert-binary-number-in-a-linked-list-to-integer/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given `head` which is a reference node to a singly-linked list. The value of each node in the linked list is either `0` or `1`. The linked list holds the binary representation of a number.

Return the _decimal value_ of the number in the linked list.

The **most significant bit** is at the head of the linked list.

**Example 1:**

![](./images/lc_1290_convert_binary_number_in_a_linked_list_to_integer_img1.png)
    
    
    **Input:** head = [1,0,1]
    **Output:** 5
    **Explanation:** (101) in base 2 = (5) in base 10
    

**Example 2:**
    
    
    **Input:** head = [0]
    **Output:** 0
    

**Constraints:**

  * The Linked List is not empty.
  * Number of nodes will not exceed `30`.
  * Each node's value is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: [Java/Python 3] Simulate binary operations. — [`Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach1.java`](./Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach1.java)

#### 📝 Explanation

Please refer to the following excellent picture from **@YaoFrankie**.

----
**Q & A**
Q1.  Can u explain what this line does: `ans = (ans << 1) | head.val`?
A1. `ans` starts with `0`, left shift `ans` for `1` bit, then bitwise `or` with `head.val`.
e.g., for test case: [0,1,0,1], the value of head is 0 -> 1 -> 0 -> 1.

You can compare it with the following, which has same result:

If anyone is having problems with bitwise operations then you can read this:
[link to article](https://dev.to/the_unconventional_coder/bit-manipulation-hacks-3n88) - credit to **@Abhinava_Ghosh**

Google "bitwise operations" if still confused.

**end of Q & A**

----

**Analysis:**
Time: O(n), space: O(1), where n is the number of nodes.

----

For more bit shift operations practice and solution, refer to [1018. Binary Prefix Divisible By 5](https://leetcode.com/problems/binary-prefix-divisible-by-5/discuss/265554/Java-7-liner-left-shift-bitwise-or-and-mod.)

_Explanation source: [original post](https://leetcode.com/problems/convert-binary-number-in-a-linked-list-to-integer/solutions/451815/)_

```java
import java.util.*;

public class Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach1 {
    public int getDecimalValue(ListNode head) {
            int ans = 0;
            while (head != null) {
                ans = (ans << 1) | head.val;
                head = head.next;
            }
            return ans;
        }
}
```

### 💡 Approach 2: ✨Easy Solution💭 || Beginner Friendly✅ || Beats💯% || With Explanation✅ || JAVA/CPP✨ — [`Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach2.java`](./Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach2.java)

#### 📝 Explanation

**💡 Intuition**

- The linked list stores a binary number where each node represents a bit — from **most significant bit (MSB)** to **least significant bit (LSB)**.

- To convert the binary number to decimal, we evaluate:

$$
 \text{Decimal Value} = a_0 \cdot 2^{n-1} + a_1 \cdot 2^{n-2} + \cdots + a_{n-1} \cdot 2^0
$$

---

**🚀 Approach**

1. **First Pass**: Traverse the linked list to calculate its length \( n \).
   We simulate this by repeatedly doubling a variable `count`:
   $$
   \text{count} = 2^n
   $$
   Then we divide once by 2 to get the actual highest power:
   $$
   \text{count} = 2^{n-1}
   $$

2. **Second Pass**: Traverse the list again to compute the decimal value.
   For each node with value $$a_i $$, do:
   $$
   \text{num} = \text{num} + a_i \cdot \text{count}
   $$
   Then reduce the count by half for the next bit:
   $$
   \text{count} = \frac{\text{count}}{2}
   $$

---

**⏱ Complexity**

- **Time Complexity**:    $$
  O(n)
  $$

- **Space Complexity**:    $$
  O(1)
  $$

---

_Explanation source: [original post](https://leetcode.com/problems/convert-binary-number-in-a-linked-list-to-integer/solutions/6955150/)_

```java
import java.util.*;

public class Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach2 {
    public int getDecimalValue(ListNode head) {
        int count = 1; // Initialize power multiplier
        int num = 0;   // Final decimal value
        ListNode cur = head;

        // First pass: find the length of the list to determine the initial power of 2
        while (cur != null) {
            cur = cur.next;
            count *= 2; // Double count for each node to simulate shifting left
        }

        count /= 2; // Adjust count (it will be one step too far after last iteration)

        cur = head; // Reset pointer to head

        // Second pass: compute decimal value
        while (cur != null) {
            num += cur.val * count; // Add the current bit's decimal contribution
            count /= 2;             // Move to the next lower power of 2
            cur = cur.next;
        }

        return num; // Return the final decimal number
    }
}
```

### 💡 Approach 3: In-place reverse and Math - Java, Beats 100% TC & Memory — [`Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach3.java`](./Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach3.java)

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
public class Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach3 {
    public int getDecimalValue(ListNode head) {
        
        ListNode ith = head, prev = null;
        while(ith!=null){
            ListNode next = ith.next;
            ith.next = prev;
            prev = ith;
            ith = next;
        }

        int res = 0, power = 0;
        while(prev!=null){
            if(prev.val == 1)res+=Math.pow(2,power);
            power++;
            prev = prev.next;
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach1Test.java`](../../../../../../test/java/leetcode/linked_list/lc_1290_convert_binary_number_in_a_linked_list_to_integer/java/Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach1Test.java)
- [`Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach2Test.java`](../../../../../../test/java/leetcode/linked_list/lc_1290_convert_binary_number_in_a_linked_list_to_integer/java/Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach2Test.java)
- [`Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach3Test.java`](../../../../../../test/java/leetcode/linked_list/lc_1290_convert_binary_number_in_a_linked_list_to_integer/java/Solution1290_ConvertBinaryNumberInALinkedListToInteger_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
