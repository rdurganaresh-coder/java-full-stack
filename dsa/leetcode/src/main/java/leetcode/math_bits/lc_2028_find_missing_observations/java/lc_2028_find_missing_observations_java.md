<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2028 — Find Missing Observations

### *Bit Manipulation & Math · Array, Math, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2028** | 🟡 Medium | Array, Math, Simulation | [`Solution2028_FindMissingObservations_Approach1.java`](./Solution2028_FindMissingObservations_Approach1.java) · [`Solution2028_FindMissingObservations_Approach2.java`](./Solution2028_FindMissingObservations_Approach2.java) | [Open Problem](https://leetcode.com/problems/find-missing-observations/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You have observations of `n + m` **6-sided** dice rolls with each face numbered from `1` to `6`. `n` of the observations went missing, and you only have the observations of `m` rolls. Fortunately, you have also calculated the **average value** of the `n + m` rolls.

You are given an integer array `rolls` of length `m` where `rolls[i]` is the value of the `i^th` observation. You are also given the two integers `mean` and `n`.

Return _an array of length_`n` _containing the missing observations such that the**average value** of the _`n + m` _rolls is**exactly** _`mean`. If there are multiple valid answers, return _any of them_. If no such array exists, return _an empty array_.

The **average value** of a set of `k` numbers is the sum of the numbers divided by `k`.

Note that `mean` is an integer, so the sum of the `n + m` rolls should be divisible by `n + m`.

**Example 1:**
    
    
    **Input:** rolls = [3,2,4,3], mean = 4, n = 2
    **Output:** [6,6]
    **Explanation:** The mean of all n + m rolls is (3 + 2 + 4 + 3 + 6 + 6) / 6 = 4.
    

**Example 2:**
    
    
    **Input:** rolls = [1,5,6], mean = 3, n = 4
    **Output:** [2,3,2,2]
    **Explanation:** The mean of all n + m rolls is (1 + 5 + 6 + 2 + 3 + 2 + 2) / 7 = 3.
    

**Example 3:**
    
    
    **Input:** rolls = [1,2,3,4], mean = 6, n = 4
    **Output:** []
    **Explanation:** It is impossible for the mean to be 6 no matter what the 4 missing rolls are.
    

**Constraints:**

  * `m == rolls.length`
  * `1 <= n, m <= 10^5`
  * `1 <= rolls[i], mean <= 6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2028_FindMissingObservations_Approach1.java`](./Solution2028_FindMissingObservations_Approach1.java)

```java
import java.util.*;

public class Solution2028_FindMissingObservations_Approach1 {

    public int[] missingRolls(int[] rolls, int mean, int n) {
        int sum = 0;
        for (int roll : rolls) {
            sum = sum + roll;
        }
        // Find the remaining sum.
        int remainingSum = mean * (n + rolls.length) - sum;
        // Check if sum is valid or not.
        if (remainingSum > 6 * n || remainingSum < n) {
            return new int[0];
        }
        int distributeMean = remainingSum / n;
        int mod = remainingSum % n;
        // Distribute the remaining mod elements in nElements array.
        int[] nElements = new int[n];
        Arrays.fill(nElements, distributeMean);
        for (int i = 0; i < mod; i++) {
            nElements[i]++;
        }
        return nElements;
    }
}
```

### 💡 Approach 2: 5 ms Beats 45.69% || with INDIAN tAdka || [cpp/ java / py]  -code — [`Solution2028_FindMissingObservations_Approach2.java`](./Solution2028_FindMissingObservations_Approach2.java)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
- Find the total sum required from `mean * (n + m)`

- Subtract the sum of known rolls to get the missing sum

- If it's not possible to distribute that sum into n values between 1 and 6 → ❌ return []

- Otherwise, greedily assign values to missing array

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g.-->

- Space complexity: $$O(n)$$
<!-- Add your space complexity here, e.g.-->

**Indian Tadka (Hinglish Style Intuition)**

Soch le bhai, tune total` n + m `dice feke the. Kuch rolls kho gaye (n), aur bacha hua rolls[] tere paas hai. Par tu lucky hai, tu total sabka average yaad rakh gaya.

Ab tere ko sirf ye dekhna hai ki:
"Kaunse n values choose karein `(1 to 6 ke beech)`, taaki total average exactly mean ho jaaye?"

Jaise:

- Tere paas rolls: [3, 2, 4, 3]
- Average: 4
- Missing: 2 rolls

To total rolls: 6, total sum chahiye =` 6 x 4 = 24`
Jo tere paas hai uska sum:` 12`
To missing ka sum hona chahiye` 24 - 12 = 12`
Ab 2 values mein 12 distribute kar: 6 + 6 ✅]

_Explanation source: [original post](https://leetcode.com/problems/find-missing-observations/solutions/8648814/)_

```java
import java.util.*;

public class Solution2028_FindMissingObservations_Approach2 {
    public int[] missingRolls(int[] rolls, int mean, int n) {
        int m = rolls.length;
        int total = mean * (n + m);
        int sum = 0;
        for (int r : rolls) sum += r;
        int missingSum = total - sum;

        if (missingSum < n || missingSum > 6 * n) return new int[0];

        int[] res = new int[n];
        Arrays.fill(res, 1);
        missingSum -= n;

        int i = 0;
        while (missingSum > 0) {
            int add = Math.min(5, missingSum);
            res[i++] += add;
            missingSum -= add;
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2028_FindMissingObservations_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2028_find_missing_observations/java/Solution2028_FindMissingObservations_Approach1Test.java)
- [`Solution2028_FindMissingObservations_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2028_find_missing_observations/java/Solution2028_FindMissingObservations_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
