<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1716 — Calculate Money in Leetcode Bank

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1716** | 🟢 Easy | Math | [`Solution1716_CalculateMoneyInLeetcodeBank_Approach1.java`](./Solution1716_CalculateMoneyInLeetcodeBank_Approach1.java) · [`Solution1716_CalculateMoneyInLeetcodeBank_Approach2.java`](./Solution1716_CalculateMoneyInLeetcodeBank_Approach2.java) · [`Solution1716_CalculateMoneyInLeetcodeBank_Approach3.java`](./Solution1716_CalculateMoneyInLeetcodeBank_Approach3.java) | [Open Problem](https://leetcode.com/problems/calculate-money-in-leetcode-bank/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Hercy wants to save money for his first car. He puts money in the Leetcode bank **every day**.

He starts by putting in `$1` on Monday, the first day. Every day from Tuesday to Sunday, he will put in `$1` more than the day before. On every subsequent Monday, he will put in `$1` more than the **previous Monday**.

Given `n`, return _the total amount of money he will have in the Leetcode bank at the end of the_`n^th` _day._

**Example 1:**
    
    
    **Input:** n = 4
    **Output:** 10
    **Explanation:** After the 4^th day, the total is 1 + 2 + 3 + 4 = 10.
    

**Example 2:**
    
    
    **Input:** n = 10
    **Output:** 37
    **Explanation:** After the 10^th day, the total is (1 + 2 + 3 + 4 + 5 + 6 + 7) + (2 + 3 + 4) = 37. Notice that on the 2^nd Monday, Hercy only puts in $2.
    

**Example 3:**
    
    
    **Input:** n = 20
    **Output:** 96
    **Explanation:** After the 20^th day, the total is (1 + 2 + 3 + 4 + 5 + 6 + 7) + (2 + 3 + 4 + 5 + 6 + 7 + 8) + (3 + 4 + 5 + 6 + 7 + 8) = 96.
    

**Constraints:**

  * `1 <= n <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1716_CalculateMoneyInLeetcodeBank_Approach1.java`](./Solution1716_CalculateMoneyInLeetcodeBank_Approach1.java)

```java
import java.util.*;

public class Solution1716_CalculateMoneyInLeetcodeBank_Approach1 {
    public int totalMoney(int n) {
        int ans = 0;
        int monday = 1;
        
        while (n > 0) {
            for (int day = 0; day < Math.min(n, 7); day++) {
                ans += monday + day;
            }
            
            n -= 7;
            monday++;
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1716_CalculateMoneyInLeetcodeBank_Approach2.java`](./Solution1716_CalculateMoneyInLeetcodeBank_Approach2.java)

```java
import java.util.*;

public class Solution1716_CalculateMoneyInLeetcodeBank_Approach2 {
    public int totalMoney(int n) {
        int k = n / 7;
        int F = 28;
        int L = 28 + (k - 1) * 7;
        int arithmeticSum = k * (F + L) / 2;
        
        int monday = 1 + k;
        int finalWeek = 0;
        for (int day = 0; day < n % 7; day++) {
            finalWeek += monday + day;
        }
        
        return arithmeticSum + finalWeek;
    }
}
```

### 💡 Approach 3: Arithmetic Progression O(1)|don't downvote intentionally — [`Solution1716_CalculateMoneyInLeetcodeBank_Approach3.java`](./Solution1716_CalculateMoneyInLeetcodeBank_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Heavy downvotes from the beginning. Several posts on the top disappear if under "top". It seems the downvote-attack to happen.
===
Arithmetic Progression done before.
Consider the arithmetic progression
$$
a, a+d, a+2d,\cdots, e=a+(r-1)d
$$
The sum is $\frac{(a+e)r}{2}$.
Add a Python 1-liner. C, Rust & Java codes are made.
**Approach**

[Please turn on English subtitles if necessary]

The 2nd version defines a function computing the sum for arithmetic progression

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$$O(1)$$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$$O(1)$$
**Code |0ms**

**Python 1-liner|0ms**

**2nd C++ Version with function arithmeticProgression runs in 0ms & beats 100%**

_Explanation source: [original post](https://leetcode.com/problems/calculate-money-in-leetcode-bank/solutions/7298375/)_

```java
import java.util.*;

public class Solution1716_CalculateMoneyInLeetcodeBank_Approach3 {
    public int totalMoney(int n) {
        final int q=n/7, r=n%7;
        return 28*q+7*q*(q-1)/2+(2*q+r+1)*r/2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1716_CalculateMoneyInLeetcodeBank_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1716_calculate_money_in_leetcode_bank/java/Solution1716_CalculateMoneyInLeetcodeBank_Approach1Test.java)
- [`Solution1716_CalculateMoneyInLeetcodeBank_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1716_calculate_money_in_leetcode_bank/java/Solution1716_CalculateMoneyInLeetcodeBank_Approach2Test.java)
- [`Solution1716_CalculateMoneyInLeetcodeBank_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1716_calculate_money_in_leetcode_bank/java/Solution1716_CalculateMoneyInLeetcodeBank_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
