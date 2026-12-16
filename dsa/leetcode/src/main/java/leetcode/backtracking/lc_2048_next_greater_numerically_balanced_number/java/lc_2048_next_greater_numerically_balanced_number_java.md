<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #2048 — Next Greater Numerically Balanced Number

### *Backtracking · Hash Table, Math, Backtracking, Counting, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2048** | 🟡 Medium | Hash Table, Math, Backtracking, Counting, Enumeration | [`Solution2048_NextGreaterNumericallyBalancedNumber_Approach1.java`](./Solution2048_NextGreaterNumericallyBalancedNumber_Approach1.java) · [`Solution2048_NextGreaterNumericallyBalancedNumber_Approach2.java`](./Solution2048_NextGreaterNumericallyBalancedNumber_Approach2.java) · [`Solution2048_NextGreaterNumericallyBalancedNumber_Approach3.java`](./Solution2048_NextGreaterNumericallyBalancedNumber_Approach3.java) | [Open Problem](https://leetcode.com/problems/next-greater-numerically-balanced-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An integer `x` is **numerically balanced** if for every digit `d` in the number `x`, there are **exactly** `d` occurrences of that digit in `x`.

Given an integer `n`, return _the**smallest numerically balanced** number **strictly greater** than _`n` _._

**Example 1:**
    
    
    **Input:** n = 1
    **Output:** 22
    **Explanation:** 
    22 is numerically balanced since:
    - The digit 2 occurs 2 times. 
    It is also the smallest numerically balanced number strictly greater than 1.
    

**Example 2:**
    
    
    **Input:** n = 1000
    **Output:** 1333
    **Explanation:** 
    1333 is numerically balanced since:
    - The digit 1 occurs 1 time.
    - The digit 3 occurs 3 times. 
    It is also the smallest numerically balanced number strictly greater than 1000.
    Note that 1022 cannot be the answer because 0 appeared more than 0 times.
    

**Example 3:**
    
    
    **Input:** n = 3000
    **Output:** 3133
    **Explanation:** 
    3133 is numerically balanced since:
    - The digit 1 occurs 1 time.
    - The digit 3 occurs 3 times.
    It is also the smallest numerically balanced number strictly greater than 3000.
    

**Constraints:**

  * `0 <= n <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2048_NextGreaterNumericallyBalancedNumber_Approach1.java`](./Solution2048_NextGreaterNumericallyBalancedNumber_Approach1.java)

```java
import java.util.*;

public class Solution2048_NextGreaterNumericallyBalancedNumber_Approach1 {

    public int nextBeautifulNumber(int n) {
        for (int i = n + 1; i <= 1224444; ++i) {
            if (isBalance(i)) {
                return i;
            }
        }
        return -1;
    }

    private boolean isBalance(int x) {
        int[] count = new int[10];
        while (x > 0) {
            count[x % 10]++;
            x /= 10;
        }
        for (int d = 0; d < 10; ++d) {
            if (count[d] > 0 && count[d] != d) {
                return false;
            }
        }
        return true;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2048_NextGreaterNumericallyBalancedNumber_Approach2.java`](./Solution2048_NextGreaterNumericallyBalancedNumber_Approach2.java)

```java
import java.util.*;

public class Solution2048_NextGreaterNumericallyBalancedNumber_Approach2 {

    private static final int[] balance = new int[] {
        1,
        22,
        122,
        212,
        221,
        333,
        1333,
        3133,
        3313,
        3331,
        4444,
        14444,
        22333,
        23233,
        23323,
        23332,
        32233,
        32323,
        32332,
        33223,
        33232,
        33322,
        41444,
        44144,
        44414,
        44441,
        55555,
        122333,
        123233,
        123323,
        123332,
        132233,
        132323,
        132332,
        133223,
        133232,
        133322,
        155555,
        212333,
        213233,
        213323,
        213332,
        221333,
        223133,
        223313,
        223331,
        224444,
        231233,
        231323,
        231332,
        232133,
        232313,
        232331,
        233123,
        233132,
        233213,
        233231,
        233312,
        233321,
        242444,
        244244,
        244424,
        244442,
        312233,
        312323,
        312332,
        313223,
        313232,
        313322,
        321233,
        321323,
        321332,
        322133,
        322313,
        322331,
        323123,
        323132,
        323213,
        323231,
        323312,
        323321,
        331223,
        331232,
        331322,
        332123,
        332132,
        332213,
        332231,
        332312,
        332321,
        333122,
        333212,
        333221,
        422444,
        424244,
        424424,
        424442,
        442244,
        442424,
        442442,
        444224,
        444242,
        444422,
        515555,
        551555,
        555155,
        555515,
        555551,
        666666,
        1224444,
    };

    public int nextBeautifulNumber(int n) {
        int i = Arrays.binarySearch(balance, n + 1);
        if (i < 0) {
            i = -i - 1;
        }
        return balance[i];
    }
}
```

### 💡 Approach 3: Next Greater Numerically Balanced Number | Most Efficient | Java | C++ | Python3 | C | C# | Go | JS — [`Solution2048_NextGreaterNumericallyBalancedNumber_Approach3.java`](./Solution2048_NextGreaterNumericallyBalancedNumber_Approach3.java)

#### 📝 Explanation

**Intuition**

- A number is numerically balanced if each digit `d` occurs exactly `d` times in the number.
For example:
  - `22` → digit `2` appears 2 times
  - `1333` → digit `1` appears 1 time, and digit `3` appears 3 times
- Instead of checking each number one by one after `n`, generate all possible numerically balanced numbers first. Since there are only a few such numbers, precomputing them makes it easy to just pick the smallest one greater than `n`.
**Approach**

1. Use backtracking to generate all valid numerically balanced numbers.
2. Maintain an array `count[d]` to track how many times each digit `d` has been used.
3. Only add a digit `d` if it has been used fewer than `d` times.
4. Stop recursion once the number exceeds a reasonable upper bound (e.g., `1224444`), since all valid balanced numbers are smaller than this.
5. During generation, if the current number is valid (each non-zero digit `d` appears exactly `d` times), add it to the list.
6. After generating all numbers, sort them and return the smallest number that is strictly greater than `n`.

**Complexity**

- Time complexity: $$O(1)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/next-greater-numerically-balanced-number/solutions/7296058/)_

```java
import java.util.*;

public class Solution2048_NextGreaterNumericallyBalancedNumber_Approach3 {
    public int nextBeautifulNumber(int n) {
        List<Integer> list = new ArrayList<>();
        generate(0, new int[10], list);
        Collections.sort(list);
        for (int num : list) {
            if (num > n) return num;
        }
        return -1;
    }
    private void generate(long num, int[] count, List<Integer> list) {
        if (num > 0 && isBeautiful(count)) {
            list.add((int) num);
        }
        if (num > 1224444) return;

        for (int d = 1; d <= 7; d++) {
            if (count[d] < d) {
                count[d]++;
                generate(num * 10 + d, count, list);
                count[d]--;
            }
        }
    }
    private boolean isBeautiful(int[] count) {
        for (int d = 1; d <= 7; d++) {
            if (count[d] != 0 && count[d] != d) return false;
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2048_NextGreaterNumericallyBalancedNumber_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_2048_next_greater_numerically_balanced_number/java/Solution2048_NextGreaterNumericallyBalancedNumber_Approach1Test.java)
- [`Solution2048_NextGreaterNumericallyBalancedNumber_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_2048_next_greater_numerically_balanced_number/java/Solution2048_NextGreaterNumericallyBalancedNumber_Approach2Test.java)
- [`Solution2048_NextGreaterNumericallyBalancedNumber_Approach3Test.java`](../../../../../../test/java/leetcode/backtracking/lc_2048_next_greater_numerically_balanced_number/java/Solution2048_NextGreaterNumericallyBalancedNumber_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
