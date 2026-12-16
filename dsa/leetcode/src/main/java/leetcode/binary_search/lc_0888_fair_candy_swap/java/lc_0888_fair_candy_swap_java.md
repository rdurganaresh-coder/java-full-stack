<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #888 — Fair Candy Swap

### *Binary Search · Array, Hash Table, Binary Search, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#888** | 🟢 Easy | Array, Hash Table, Binary Search, Sorting | [`Solution0888_FairCandySwap.java`](./Solution0888_FairCandySwap.java) | [Open Problem](https://leetcode.com/problems/fair-candy-swap/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Alice and Bob have a different total number of candies. You are given two integer arrays `aliceSizes` and `bobSizes` where `aliceSizes[i]` is the number of candies of the `i^th` box of candy that Alice has and `bobSizes[j]` is the number of candies of the `j^th` box of candy that Bob has.

Since they are friends, they would like to exchange one candy box each so that after the exchange, they both have the same total amount of candy. The total amount of candy a person has is the sum of the number of candies in each box they have.

Return a _n integer array_`answer` _where_`answer[0]`_is the number of candies in the box that Alice must exchange, and_`answer[1]`_is the number of candies in the box that Bob must exchange_. If there are multiple answers, you may **return any** one of them. It is guaranteed that at least one answer exists.

**Example 1:**
    
    
    **Input:** aliceSizes = [1,1], bobSizes = [2,2]
    **Output:** [1,2]
    

**Example 2:**
    
    
    **Input:** aliceSizes = [1,2], bobSizes = [2,3]
    **Output:** [1,2]
    

**Example 3:**
    
    
    **Input:** aliceSizes = [2], bobSizes = [1,3]
    **Output:** [2,3]
    

**Constraints:**

  * `1 <= aliceSizes.length, bobSizes.length <= 10^4`
  * `1 <= aliceSizes[i], bobSizes[j] <= 10^5`
  * Alice and Bob have a different total number of candies.
  * There will be at least one valid answer for the given input.

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 99.22%✅| Easy & Optimized Solution | JAVA/C++/Python/JS |  — [`Solution0888_FairCandySwap.java`](./Solution0888_FairCandySwap.java)

#### 📝 Explanation

**🧠 Intuition**

We want Alice and Bob to have equal total candies after swapping one candy each.

Let:
- sumA = total candies of Alice
- sumB = total candies of Bob

If Alice gives `a` and receives `b`, then:
- New Alice sum = sumA - a + b
- New Bob sum = sumB - b + a

To balance:
sumA - a + b = sumB - b + a

Solving:
2(b - a) = sumB - sumA
b = a + (sumB - sumA) / 2

So for every candy `a` in Alice, we just need to find if Bob has:
b = a + diff

---

**🚀 Approach**

1. Calculate sumA and sumB
2. Compute diff = (sumB - sumA) / 2
3. Store all Bob’s candies in a HashSet for fast lookup
4. Iterate through Alice’s candies:
   - Check if (a + diff) exists in the set
5. Return the pair [a, a + diff]

---

**⏱️ Complexity**

- Time complexity: $$O(n + m)$$
  (one pass for sums + one pass + set lookup)

- Space complexity: $$O(m)$$
  (HashSet to store Bob’s candies)

_Explanation source: [original post](https://leetcode.com/problems/fair-candy-swap/solutions/7732635/)_

```java
import java.util.*;

public class Solution0888_FairCandySwap {
    public int[] fairCandySwap(int[] alice, int[] bob) {
        int sumA = 0, sumB = 0;

        for (int a : alice) sumA += a;
        for (int b : bob) sumB += b;

        int diff = (sumB - sumA) / 2;
        Set<Integer> setB = new HashSet<>();
        for (int b : bob) setB.add(b);

        for (int a : alice) {
            if (setB.contains(a + diff)) {
                return new int[]{a, a + diff};
            }
        }
        return new int[]{};
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0888_FairCandySwapTest.java`](../../../../../../test/java/leetcode/binary_search/lc_0888_fair_candy_swap/java/Solution0888_FairCandySwapTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
