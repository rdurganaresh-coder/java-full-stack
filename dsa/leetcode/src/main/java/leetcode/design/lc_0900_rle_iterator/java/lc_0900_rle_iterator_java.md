<a id="top"></a>

[← Back to Design & Data Structures](../../README.md)

<div align="center">

# 🧩 #900 — RLE Iterator

### *Design & Data Structures · Array, Design, Counting, Iterator*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#900** | 🟡 Medium | Array, Design, Counting, Iterator | [`Solution0900_RleIterator.java`](./Solution0900_RleIterator.java) | [Open Problem](https://leetcode.com/problems/rle-iterator/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

We can use run-length encoding (i.e., **RLE**) to encode a sequence of integers. In a run-length encoded array of even length `encoding` (**0-indexed**), for all even `i`, `encoding[i]` tells us the number of times that the non-negative integer value `encoding[i + 1]` is repeated in the sequence.

  * For example, the sequence `arr = [8,8,8,5,5]` can be encoded to be `encoding = [3,8,2,5]`. `encoding = [3,8,0,9,2,5]` and `encoding = [2,8,1,8,2,5]` are also valid **RLE** of `arr`.



Given a run-length encoded array, design an iterator that iterates through it.

Implement the `RLEIterator` class:

  * `RLEIterator(int[] encoded)` Initializes the object with the encoded array `encoded`.
  * `int next(int n)` Exhausts the next `n` elements and returns the last element exhausted in this way. If there is no element left to exhaust, return `-1` instead.



**Example 1:**
    
    
    **Input**
    ["RLEIterator", "next", "next", "next", "next"]
    [[[3, 8, 0, 9, 2, 5]], [2], [1], [1], [2]]
    **Output**
    [null, 8, 8, 5, -1]
    
    **Explanation**
    RLEIterator rLEIterator = new RLEIterator([3, 8, 0, 9, 2, 5]); // This maps to the sequence [8,8,8,5,5].
    rLEIterator.next(2); // exhausts 2 terms of the sequence, returning 8. The remaining sequence is now [8, 5, 5].
    rLEIterator.next(1); // exhausts 1 term of the sequence, returning 8. The remaining sequence is now [5, 5].
    rLEIterator.next(1); // exhausts 1 term of the sequence, returning 5. The remaining sequence is now [5].
    rLEIterator.next(2); // exhausts 2 terms, returning -1. This is because the first term exhausted was 5,
    but the second term did not exist. Since the last term exhausted does not exist, we return -1.
    

**Constraints:**

  * `2 <= encoding.length <= 1000`
  * `encoding.length` is even.
  * `0 <= encoding[i] <= 10^9`
  * `1 <= n <= 10^9`
  * At most `1000` calls will be made to `next`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0900_RleIterator.java`](./Solution0900_RleIterator.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Runtime: 4 ms, faster than 100.00% of Java online submissions for RLE Iterator.
Memory Usage: 39.4 MB, less than 47.86% of Java online submissions for RLE Iterator.

_Explanation source: [original post](https://leetcode.com/problems/rle-iterator/solutions/1418913/)_

```java
import java.util.*;

public class Solution0900_RleIterator {
    class RLEIterator {
    
        public RLEIterator(int[] encoding) {
            
        }
        
        public int next(int n) {
            
        }
    }
    
    /**
     * Your RLEIterator object will be instantiated and called as such:
     * RLEIterator obj = new RLEIterator(encoding);
     * int param_1 = obj.next(n);
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0900_RleIteratorTest.java`](../../../../../../test/java/leetcode/design/lc_0900_rle_iterator/java/Solution0900_RleIteratorTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
