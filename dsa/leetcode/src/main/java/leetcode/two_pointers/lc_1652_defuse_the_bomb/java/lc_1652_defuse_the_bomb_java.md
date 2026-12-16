<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1652 — Defuse the Bomb

### *Sliding Window & Two Pointers · Array, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1652** | 🟢 Easy | Array, Sliding Window | [`Solution1652_DefuseTheBomb_Approach1.java`](./Solution1652_DefuseTheBomb_Approach1.java) · [`Solution1652_DefuseTheBomb_Approach2.java`](./Solution1652_DefuseTheBomb_Approach2.java) | [Open Problem](https://leetcode.com/problems/defuse-the-bomb/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have a bomb to defuse, and your time is running out! Your informer will provide you with a **circular** array `code` of length of `n` and a key `k`.

To decrypt the code, you must replace every number. All the numbers are replaced **simultaneously**.

  * If `k > 0`, replace the `i^th` number with the sum of the **next** `k` numbers.
  * If `k < 0`, replace the `i^th` number with the sum of the **previous** -`k` numbers.
  * If `k == 0`, replace the `i^th` number with `0`.



As `code` is circular, the next element of `code[n-1]` is `code[0]`, and the previous element of `code[0]` is `code[n-1]`.

Given the **circular** array `code` and an integer key `k`, return _the decrypted code to defuse the bomb_!

**Example 1:**
    
    
    **Input:** code = [5,7,1,4], k = 3
    **Output:** [12,10,16,13]
    **Explanation:** Each number is replaced by the sum of the next 3 numbers. The decrypted code is [7+1+4, 1+4+5, 4+5+7, 5+7+1]. Notice that the numbers wrap around.
    

**Example 2:**
    
    
    **Input:** code = [1,2,3,4], k = 0
    **Output:** [0,0,0,0]
    **Explanation:** When k is zero, the numbers are replaced by 0. 
    

**Example 3:**
    
    
    **Input:** code = [2,4,9,3], k = -2
    **Output:** [12,5,6,13]
    **Explanation:** The decrypted code is [3+9, 2+3, 4+2, 9+4]. Notice that the numbers wrap around again. If k is negative, the sum is of the **previous** numbers.
    

**Constraints:**

  * `n == code.length`
  * `1 <= n <= 100`
  * `1 <= code[i] <= 100`
  * `-(n - 1) <= k <= n - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1652_DefuseTheBomb_Approach1.java`](./Solution1652_DefuseTheBomb_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**1 Simple and Short, probably not enough for Interview (from video 1st)**

- Complexity: Time O(n * k) (strict |k|) & Space O(n)

**2 Simple Sliding Window (allmost all 100% but not always, can do better) (from video 2nd)**

**3 Sliding Window (ALL beats 100%, optimal RAM)**

- Complexity: Time O(n) & Space O(n) (without output array O(1))

C++:

C#:

---

**Bonus: #4 Overkill, Space O(1) (beats 100%)**

- Complexity: Time O(n) & Space O(1)

_Explanation source: [original post](https://leetcode.com/problems/defuse-the-bomb/solutions/6058122/)_

```java
import java.util.*;

public class Solution1652_DefuseTheBomb_Approach1 {

    public int[] decrypt(int[] code, int k) {
        int[] result = new int[code.length];
        // If k is 0, return the result directly.
        if (k == 0) {
            return result;
        }
        for (int i = 0; i < result.length; i++) {
            if (k > 0) {
                // If k is greater than 0, store the sum of next k numbers.
                for (int j = i + 1; j < i + k + 1; j++) {
                    result[i] += code[j % code.length];
                }
            } else {
                // If k is less than 0, store the sum of previous -1*k numbers.
                for (int j = i - Math.abs(k); j < i; j++) {
                    result[i] += code[(j + code.length) % code.length];
                }
            }
        }
        return result;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1652_DefuseTheBomb_Approach2.java`](./Solution1652_DefuseTheBomb_Approach2.java)

```java
import java.util.*;

public class Solution1652_DefuseTheBomb_Approach2 {

    public int[] decrypt(int[] code, int k) {
        int[] result = new int[code.length];
        if (k == 0) return result;
        // Define the initial window and initial sum
        int start = 1, end = k, sum = 0;
        // If k < 0, the starting point will be end of the array.
        if (k < 0) {
            start = code.length - Math.abs(k);
            end = code.length - 1;
        }
        for (int i = start; i <= end; i++) sum += code[i];
        // Scan through the code array as i moving to the right, update the window sum.
        for (int i = 0; i < code.length; i++) {
            result[i] = sum;
            sum -= code[(start) % code.length];
            sum += code[(end + 1) % code.length];
            start++;
            end++;
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1652_DefuseTheBomb_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1652_defuse_the_bomb/java/Solution1652_DefuseTheBomb_Approach1Test.java)
- [`Solution1652_DefuseTheBomb_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1652_defuse_the_bomb/java/Solution1652_DefuseTheBomb_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
