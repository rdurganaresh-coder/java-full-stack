<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #967 — Numbers With Same Consecutive Differences

### *Backtracking · Backtracking, Breadth-First Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#967** | 🟡 Medium | Backtracking, Breadth-First Search | [`Solution0967_NumbersWithSameConsecutiveDifferences_Approach1.java`](./Solution0967_NumbersWithSameConsecutiveDifferences_Approach1.java) · [`Solution0967_NumbersWithSameConsecutiveDifferences_Approach2.java`](./Solution0967_NumbersWithSameConsecutiveDifferences_Approach2.java) | [Open Problem](https://leetcode.com/problems/numbers-with-same-consecutive-differences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given two integers n and k, return _an array of all the integers of length_`n` _where the difference between every two consecutive digits is_`k`. You may return the answer in **any order**.

Note that the integers should not have leading zeros. Integers as `02` and `043` are not allowed.

**Example 1:**
    
    
    **Input:** n = 3, k = 7
    **Output:** [181,292,707,818,929]
    **Explanation:** Note that 070 is not a valid number, because it has leading zeroes.
    

**Example 2:**
    
    
    **Input:** n = 2, k = 1
    **Output:** [10,12,21,23,32,34,43,45,54,56,65,67,76,78,87,89,98]
    

**Constraints:**

  * `2 <= n <= 9`
  * `0 <= k <= 9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0967_NumbersWithSameConsecutiveDifferences_Approach1.java`](./Solution0967_NumbersWithSameConsecutiveDifferences_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

We initial the current result with all 1-digit numbers,
like `cur = [1, 2, 3, 4, 5, 6, 7, 8, 9]`.

Each turn, for each `x` in `cur`,
we get its last digit `y = x % 10`.
If `y + K < 10`, we add `x * 10 + y + K` to the new list.
If `y - K >= 0`, we add `x * 10 + y - K` to the new list.

We repeat this step `N - 1` times and return the final result.
<br>

**Complexity**

If `K >= 5`, time and Space `O(N)`
If `K <= 4`, time and space `O(2^N)`
<br>

**Java:**

**C++:**

**Python:**

_Explanation source: [original post](https://leetcode.com/problems/numbers-with-same-consecutive-differences/solutions/211183/)_

```java
import java.util.*;

public class Solution0967_NumbersWithSameConsecutiveDifferences_Approach1 {

    public int[] numsSameConsecDiff(int N, int K) {
        if (N == 1)
            return new int[] {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

        List<Integer> results = new ArrayList<Integer>();
        for (int num = 1; num < 10; ++num)
            this.DFS(N - 1, num, K, results);

        // convert the ArrayList to int[]
        return results.stream().mapToInt(i->i).toArray();
    }

    protected void DFS(int N, int num, int K, List<Integer> results) {
        if (N == 0) {
            results.add(num);
            return;
        }
        List<Integer> nextDigits = new ArrayList<>();

        Integer tailDigit = num % 10;
        nextDigits.add(tailDigit + K);
        if (K != 0)
            nextDigits.add(tailDigit - K);
        for (Integer nextDigit : nextDigits) {
            if (0 <= nextDigit && nextDigit < 10) {
                Integer newNum = num * 10 + nextDigit;
                this.DFS(N - 1, newNum, K, results);
            }
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0967_NumbersWithSameConsecutiveDifferences_Approach2.java`](./Solution0967_NumbersWithSameConsecutiveDifferences_Approach2.java)

```java
import java.util.*;

public class Solution0967_NumbersWithSameConsecutiveDifferences_Approach2 {

    public int[] numsSameConsecDiff(int N, int K) {

        if (N == 1)
            return new int[] {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

        List<Integer> queue = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        for(int level = 1; level < N; ++ level) {
            ArrayList<Integer> nextQueue = new ArrayList<>();
            // iterate through each number within the level
            for (Integer num : queue) {
                Integer tailDigit = num % 10;

                ArrayList<Integer> nextDigits = new ArrayList<>();
                nextDigits.add(tailDigit + K);
                if (K != 0)
                    nextDigits.add(tailDigit - K);
                for (Integer nextDigit : nextDigits) {
                    if (0 <= nextDigit && nextDigit < 10) {
                        Integer newNum = num * 10 + nextDigit;
                        nextQueue.add(newNum);
                    }
                }
            }
            // prepare for the next level
            queue = nextQueue;
        }

        return queue.stream().mapToInt(i->i).toArray();
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0967_NumbersWithSameConsecutiveDifferences_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0967_numbers_with_same_consecutive_differences/java/Solution0967_NumbersWithSameConsecutiveDifferences_Approach1Test.java)
- [`Solution0967_NumbersWithSameConsecutiveDifferences_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0967_numbers_with_same_consecutive_differences/java/Solution0967_NumbersWithSameConsecutiveDifferences_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
