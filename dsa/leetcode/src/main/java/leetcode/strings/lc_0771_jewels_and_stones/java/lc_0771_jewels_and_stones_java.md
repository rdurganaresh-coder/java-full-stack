<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #771 — Jewels and Stones

### *Strings · Hash Table, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#771** | 🟢 Easy | Hash Table, String | [`Solution0771_JewelsAndStones.java`](./Solution0771_JewelsAndStones.java) | [Open Problem](https://leetcode.com/problems/jewels-and-stones/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You're given strings `jewels` representing the types of stones that are jewels, and `stones` representing the stones you have. Each character in `stones` is a type of stone you have. You want to know how many of the stones you have are also jewels.

Letters are case sensitive, so `"a"` is considered a different type of stone from `"A"`.

**Example 1:**
    
    
    **Input:** jewels = "aA", stones = "aAAbbbb"
    **Output:** 3
    

**Example 2:**
    
    
    **Input:** jewels = "z", stones = "ZZ"
    **Output:** 0
    

**Constraints:**

  * `1 <= jewels.length, stones.length <= 50`
  * `jewels` and `stones` consist of only English letters.
  * All the characters of `jewels` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Clean ✅ | Simple & Easy 🧠 | 100% Beats 🔥 | Super Efficient ⚡ — [`Solution0771_JewelsAndStones.java`](./Solution0771_JewelsAndStones.java)

#### 📝 Explanation

**Intuition**

This problem asks us to count how many stones are actually jewels by checking each jewel type against the collection of stones. For each type of jewel, we need to count how many stones of that type we have, then sum up all these counts to get the total number of jewels in our stone collection.

**Approach**

We'll use a jewel-by-jewel counting strategy:
1. **Jewel iteration**: Process each character in the jewels string as a jewel type
2. **Existence check**: Verify if the current jewel type exists in the stones collection
3. **Frequency counting**: Count all occurrences of this jewel type in stones using `count()`
4. **Accumulation**: Add the count to our running total
5. **Complete aggregation**: Sum counts for all jewel types to get final result

This approach ensures we count all instances of each jewel type that appears in our stone collection.

**Complexity**

- Time complexity: $$O(j \times s)$$
  Where j is the length of jewels and s is the length of stones, due to calling `count()` for each jewel type.

- Space complexity: $$O(1)$$
  We only use constant extra space for the counter variable.

_Explanation source: [original post](https://leetcode.com/problems/jewels-and-stones/solutions/7227471/)_

```java
import java.util.*;

public class Solution0771_JewelsAndStones {
    public int numJewelsInStones(String jewels, String stones) {
        int count = 0;
        for (char j : jewels.toCharArray()) {
            for (char s : stones.toCharArray()) {
                if (j == s) {
                    count++;
                }
            }
        }
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0771_JewelsAndStonesTest.java`](../../../../../../test/java/leetcode/strings/lc_0771_jewels_and_stones/java/Solution0771_JewelsAndStonesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
