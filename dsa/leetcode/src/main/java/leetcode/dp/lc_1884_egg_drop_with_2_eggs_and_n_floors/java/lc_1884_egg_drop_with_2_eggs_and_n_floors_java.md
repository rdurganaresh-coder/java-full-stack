<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1884 — Egg Drop With 2 Eggs and N Floors

### *Dynamic Programming · Math, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1884** | 🟡 Medium | Math, Dynamic Programming | [`Solution1884_EggDropWith2EggsAndNFloors.java`](./Solution1884_EggDropWith2EggsAndNFloors.java) | [Open Problem](https://leetcode.com/problems/egg-drop-with-2-eggs-and-n-floors/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given **two identical** eggs and you have access to a building with `n` floors labeled from `1` to `n`.

You know that there exists a floor `f` where `0 <= f <= n` such that any egg dropped at a floor **higher** than `f` will **break** , and any egg dropped **at or below** floor `f` will **not break**.

In each move, you may take an **unbroken** egg and drop it from any floor `x` (where `1 <= x <= n`). If the egg breaks, you can no longer use it. However, if the egg does not break, you may **reuse** it in future moves.

Return _the**minimum number of moves** that you need to determine **with certainty** what the value of _`f` is.

**Example 1:**
    
    
    **Input:** n = 2
    **Output:** 2
    **Explanation:** We can drop the first egg from floor 1 and the second egg from floor 2.
    If the first egg breaks, we know that f = 0.
    If the second egg breaks but the first egg didn't, we know that f = 1.
    Otherwise, if both eggs survive, we know that f = 2.
    

**Example 2:**
    
    
    **Input:** n = 100
    **Output:** 14
    **Explanation:** One optimal strategy is:
    - Drop the 1st egg at floor 9. If it breaks, we know f is between 0 and 8. Drop the 2nd egg starting from floor 1 and going up one at a time to find f within 8 more drops. Total drops is 1 + 8 = 9.
    - If the 1st egg does not break, drop the 1st egg again at floor 22. If it breaks, we know f is between 9 and 21. Drop the 2nd egg starting from floor 10 and going up one at a time to find f within 12 more drops. Total drops is 2 + 12 = 14.
    - If the 1st egg does not break again, follow a similar process dropping the 1st egg from floors 34, 45, 55, 64, 72, 79, 85, 90, 94, 97, 99, and 100.
    Regardless of the outcome, it takes at most 14 drops to determine f.
    

**Constraints:**

  * `1 <= n <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Asked in USA based company for swe Role as puzzel  — [`Solution1884_EggDropWith2EggsAndNFloors.java`](./Solution1884_EggDropWith2EggsAndNFloors.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- We want to minimize the worst-case number of moves, but we have only 2 eggs.

- If we had 1 egg, we'd have to go floor-by-floor — worst-case n moves.

- But with 2 eggs, we can take calculated risks with the first egg to reduce the range, then linearly test the remaining range with the second.

💡 This leads to the decreasing step drop strategy.

**Approach**

<!-- Describe your approach to solving the problem. -->
Let’s say we drop the first egg from:

- Floor x

- Then x + (x-1)

- Then x + (x-1) + (x-2) ...

- Until the sum x + (x-1) + ... + 1 reaches or exceeds n

Why this strategy?

- It guarantees that in the worst-case, you never need more than x moves.

- If the first egg breaks at the i-th move, you have exactly i-1 moves left to linearly search with the second egg in the previous range.

**Complexity**

- Time complexity:$$O(√n)$$ — The loop runs until sum exceeds n, which happens roughly around `x = √(2n)`
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(1)$$ — No extra space used
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**INDINA tAdka**

Imagine karo ek 100-floor ki building hai, aur tumhare paas sirf 2 ande (eggs) hain. Tumhe pata lagana hai ki kaunsa maximum floor hai jahan tak ande ko feko toh na toote, lekin agar usse upar feka toh toot jaaye.

Agar sirf 1 anda hota, toh kya karte? Ek ek floor pe test karte — 1, 2, 3... n
➡️ Worst case = n moves 😓

Lekin bhai! Tumhare paas 2 ande hain!

Toh pehle wale ande ko smartly feko — lekin itna smartly ki agar toot jaaye toh doosre wale anda se baaki floors line-by-line check kar pao within same number of moves.

Yahi se aata hai triangular number logic — drop karo:

Jab tak ye total sum ≥ n na ho jaaye.

_Explanation source: [original post](https://leetcode.com/problems/egg-drop-with-2-eggs-and-n-floors/solutions/6997794/)_

```java
import java.util.*;

public class Solution1884_EggDropWith2EggsAndNFloors {
    public int twoEggDrop(int n) {
        for (int i = 1; i <= n; i++) {
            if ((i * (i + 1)) / 2 >= n) {
                return i;
            }
        }
        return n;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1884_EggDropWith2EggsAndNFloorsTest.java`](../../../../../../test/java/leetcode/dp/lc_1884_egg_drop_with_2_eggs_and_n_floors/java/Solution1884_EggDropWith2EggsAndNFloorsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
