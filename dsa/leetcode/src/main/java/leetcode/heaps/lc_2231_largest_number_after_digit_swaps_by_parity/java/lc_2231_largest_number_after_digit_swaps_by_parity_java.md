<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2231 — Largest Number After Digit Swaps by Parity

### *Heaps & Priority Queues · Sorting, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2231** | 🟢 Easy | Sorting, Heap (Priority Queue) | [`Solution2231_LargestNumberAfterDigitSwapsByParity.java`](./Solution2231_LargestNumberAfterDigitSwapsByParity.java) | [Open Problem](https://leetcode.com/problems/largest-number-after-digit-swaps-by-parity/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a positive integer `num`. You may swap any two digits of `num` that have the same **parity** (i.e. both odd digits or both even digits).

Return _the**largest** possible value of _`num` _after**any** number of swaps._

**Example 1:**
    
    
    **Input:** num = 1234
    **Output:** 3412
    **Explanation:** Swap the digit 3 with the digit 1, this results in the number 3214.
    Swap the digit 2 with the digit 4, this results in the number 3412.
    Note that there may be other sequences of swaps but it can be shown that 3412 is the largest possible number.
    Also note that we may not swap the digit 4 with the digit 1 since they are of different parities.
    

**Example 2:**
    
    
    **Input:** num = 65875
    **Output:** 87655
    **Explanation:** Swap the digit 8 with the digit 6, this results in the number 85675.
    Swap the first digit 5 with the digit 7, this results in the number 87655.
    Note that there may be other sequences of swaps but it can be shown that 87655 is the largest possible number.
    

**Constraints:**

  * `1 <= num <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Largest Number After Digit Swaps By Parity || Efficient Approach — [`Solution2231_LargestNumberAfterDigitSwapsByParity.java`](./Solution2231_LargestNumberAfterDigitSwapsByParity.java)

#### 📝 Explanation

**Intuition**

The problem is to rearrange the digits of an integer num to form the largest possible number while maintaining the parity (even or odd) of each digit in its original position. The core idea is to separate the even and odd digits, sort them in descending order, and then reconstruct the number while preserving the original parity of each position.
<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

1. Segregate Digits:
    - Convert the number into a string to extract individual digits.
    - Use two max-heaps (priority queues) to store the even and odd digits separately, sorted in descending order.

2. Reconstruct the Number:
    - Traverse the digits of the original number.
    - For each digit, replace it with the largest available digit of the same parity from the respective heap.

3. Return the Result:
    - Convert the reconstructed string into an integer and return it.
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity: $$O(dlogd)$$
    - Extracting digits: O(d), where d is the number of digits in num.
    - Heap operations (insertion and extraction): O(dlogd).
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(d)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/largest-number-after-digit-swaps-by-parity/solutions/6218388/)_

```java
import java.util.*;

public class Solution2231_LargestNumberAfterDigitSwapsByParity {
    public int largestInteger(int num) {
        PriorityQueue<Integer> evenMaxHeap = new PriorityQueue<>(Collections.reverseOrder());
        PriorityQueue<Integer> oddMaxHeap = new PriorityQueue<>(Collections.reverseOrder());
        
        // Store the digits of the number and segregate even and odd digits
        String numStr = String.valueOf(num);
        for (char ch : numStr.toCharArray()) {
            int digit = ch - '0';
            if (digit % 2 == 0) {
                evenMaxHeap.add(digit);
            } else {
                oddMaxHeap.add(digit);
            }
        }
        
        StringBuilder result = new StringBuilder();
        
        // Construct the largest integer by replacing digits with those from the heaps
        for (char ch : numStr.toCharArray()) {
            int digit = ch - '0';
            if (digit % 2 == 0) {
                result.append(evenMaxHeap.poll());
            } else {
                result.append(oddMaxHeap.poll());
            }
        }
        
        return Integer.parseInt(result.toString());
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2231_LargestNumberAfterDigitSwapsByParityTest.java`](../../../../../../test/java/leetcode/heaps/lc_2231_largest_number_after_digit_swaps_by_parity/java/Solution2231_LargestNumberAfterDigitSwapsByParityTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
