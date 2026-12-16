<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #1286 — Iterator for Combination

### *Backtracking · String, Backtracking, Design, Iterator*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1286** | 🟡 Medium | String, Backtracking, Design, Iterator | [`Solution1286_IteratorForCombination.java`](./Solution1286_IteratorForCombination.java) | [Open Problem](https://leetcode.com/problems/iterator-for-combination/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Design the `CombinationIterator` class:

  * `CombinationIterator(string characters, int combinationLength)` Initializes the object with a string `characters` of **sorted distinct** lowercase English letters and a number `combinationLength` as arguments.
  * `next()` Returns the next combination of length `combinationLength` in **lexicographical order**.
  * `hasNext()` Returns `true` if and only if there exists a next combination.



**Example 1:**
    
    
    **Input**
    ["CombinationIterator", "next", "hasNext", "next", "hasNext", "next", "hasNext"]
    [["abc", 2], [], [], [], [], [], []]
    **Output**
    [null, "ab", true, "ac", true, "bc", false]
    
    **Explanation**
    CombinationIterator itr = new CombinationIterator("abc", 2);
    itr.next();    // return "ab"
    itr.hasNext(); // return True
    itr.next();    // return "ac"
    itr.hasNext(); // return True
    itr.next();    // return "bc"
    itr.hasNext(); // return False
    

**Constraints:**

  * `1 <= combinationLength <= characters.length <= 15`
  * All the characters of `characters` are **unique**.
  * At most `10^4` calls will be made to `next` and `hasNext`.
  * It is guaranteed that all calls of the function `next` are valid.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1286_IteratorForCombination.java`](./Solution1286_IteratorForCombination.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

1. Use precomputation to generate permutation, return the permutation in order when queried through next() method.
2. Approach: Iterate through chars in the given \'characters\' string. At each index either
\ti)  Include the char at that index in current string and move forward.
\tii) Skip the char at that index and move forward.

_Explanation source: [original post](https://leetcode.com/problems/iterator-for-combination/solutions/452300/)_

```java
import java.util.*;

public class Solution1286_IteratorForCombination {
    class CombinationIterator {
    
        public CombinationIterator(String characters, int combinationLength) {
            
        }
        
        public String next() {
            
        }
        
        public boolean hasNext() {
            
        }
    }
    
    /**
     * Your CombinationIterator object will be instantiated and called as such:
     * CombinationIterator obj = new CombinationIterator(characters, combinationLength);
     * String param_1 = obj.next();
     * boolean param_2 = obj.hasNext();
     */
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1286_IteratorForCombinationTest.java`](../../../../../../test/java/leetcode/backtracking/lc_1286_iterator_for_combination/java/Solution1286_IteratorForCombinationTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
