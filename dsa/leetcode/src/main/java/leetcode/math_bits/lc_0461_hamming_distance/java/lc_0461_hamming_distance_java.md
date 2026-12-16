<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #461 — Hamming Distance

### *Bit Manipulation & Math · Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#461** | 🟢 Easy | Bit Manipulation | [`Solution0461_HammingDistance.java`](./Solution0461_HammingDistance.java) | [Open Problem](https://leetcode.com/problems/hamming-distance/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The [Hamming distance](https://en.wikipedia.org/wiki/Hamming_distance) between two integers is the number of positions at which the corresponding bits are different.

Given two integers `x` and `y`, return _the**Hamming distance** between them_.

**Example 1:**
    
    
    **Input:** x = 1, y = 4
    **Output:** 2
    **Explanation:**
    1   (0 0 0 1)
    4   (0 1 0 0)
           ↑   ↑
    The above arrows point to positions where the corresponding bits are different.
    

**Example 2:**
    
    
    **Input:** x = 3, y = 1
    **Output:** 1
    

**Constraints:**

  * `0 <= x, y <= 2^31 - 1`



**Note:** This question is the same as [ 2220: Minimum Bit Flips to Convert Number.](https://leetcode.com/problems/minimum-bit-flips-to-convert-number/description/)

---

## ☕ Java Solutions

### 💡 Approach 1: Bitwise Compare | Beats 100% | O(log N) | Python + Java — [`Solution0461_HammingDistance.java`](./Solution0461_HammingDistance.java)

#### 📝 Explanation

**Intuition**

The Hamming distance between two integers is the number of bit positions where they differ. We compare the two numbers bit by bit starting from the least-significant bit and count every position where the bits don't match

---

**Approach**

- If `x == y` the numbers are the same, so we return 0
- Otherwise, we repeatedly extract the lowest bit of each number using % 2 and discard it using floor division // 2
- We process the bits while either number still has bits left `x > 0 || y > 0`
- When one number runs out of bits, its current bit is treated as 0 which allows us to handle numbers of different lengths
- Each time the extracted bits differ `x_bit != y_bit` we increment the counter
- We return `count` once both numbers are exhausted

---

**Complexity**

- Time complexity: $O(\log(\max(x, y)))$ — equivalently $O(1)$ for fixed 32-bit integers, since the loop runs once per bit
- Space complexity: $O(1)$ — only a few variables are used regardless of the input

---

**If this helped, please Upvote! 🙂**

---

_Explanation source: [original post](https://leetcode.com/problems/hamming-distance/solutions/8328998/)_

```java
import java.util.*;

public class Solution0461_HammingDistance {
    public int hammingDistance(int x, int y) {
        int count = 0;
        
        
        if (x == y)
            return count;
        
        
        while (x > 0 || y > 0) {
            int xBit = 0;
            int yBit = 0;
            
            
            if (x > 0) {
                xBit = x % 2;
                x = Math.floorDiv(x, 2);
            }
            
            
            if (y > 0) {
                yBit = y % 2;
                y = Math.floorDiv(y, 2);
            }
            
            
            if (xBit != yBit)
                count++;
        }
        
        
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0461_HammingDistanceTest.java`](../../../../../../test/java/leetcode/math_bits/lc_0461_hamming_distance/java/Solution0461_HammingDistanceTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
