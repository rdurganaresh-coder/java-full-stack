<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #470 — Implement Rand10() Using Rand7()

### *Bit Manipulation & Math · Math, Rejection Sampling, Randomized, Probability and Statistics*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#470** | 🟡 Medium | Math, Rejection Sampling, Randomized, Probability and Statistics | [`Solution0470_ImplementRand10UsingRand7_Approach1.java`](./Solution0470_ImplementRand10UsingRand7_Approach1.java) · [`Solution0470_ImplementRand10UsingRand7_Approach2.java`](./Solution0470_ImplementRand10UsingRand7_Approach2.java) | [Open Problem](https://leetcode.com/problems/implement-rand10-using-rand7/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the **API** `rand7()` that generates a uniform random integer in the range `[1, 7]`, write a function `rand10()` that generates a uniform random integer in the range `[1, 10]`. You can only call the API `rand7()`, and you shouldn't call any other API. Please **do not** use a language's built-in random API.

Each test case will have one **internal** argument `n`, the number of times that your implemented function `rand10()` will be called while testing. Note that this is **not an argument** passed to `rand10()`.

**Example 1:**
    
    
    **Input:** n = 1
    **Output:** [2]
    

**Example 2:**
    
    
    **Input:** n = 2
    **Output:** [2,8]
    

**Example 3:**
    
    
    **Input:** n = 3
    **Output:** [3,8,10]
    

**Constraints:**

  * `1 <= n <= 10^5`



**Follow up:**

  * What is the [expected value](https://en.wikipedia.org/wiki/Expected_value) for the number of calls to `rand7()` function?
  * Could you minimize the number of calls to `rand7()`?

---

## ☕ Java Solutions

### 💡 Approach 1: ✅ Efficient rand10() Generation || 🚀 Rejection Sampling || 💡 Constant Time — [`Solution0470_ImplementRand10UsingRand7_Approach1.java`](./Solution0470_ImplementRand10UsingRand7_Approach1.java)

#### 📝 Explanation

**Intuition**

To generate a random number between 1 and 10 using the `rand7()` function, my first thought was to combine two calls to `rand7()` in a way that ensures uniform distribution. By rejecting certain outcomes and mapping others, we can achieve the desired range.

**Approach**

1. **Rejection Sampling**:
   - Use two calls to `rand7()` to generate two values, `val1` and `val2`.
   - Reject `val1` if it is 7 to ensure uniformity.
   - Reject `val2` if it is greater than 5 to limit its range to 1-5.
2. **Mapping**:
   - If `val1` is less than 4, return `val2` (which is in the range 1-5).
   - If `val1` is 4 or greater, return `val2 + 5` (which shifts the range to 6-10).
3. This ensures that each number from 1 to 10 has an equal probability of being selected.

**Complexity**

- **Time complexity**: $$O(1)$$ on average
  - The algorithm uses rejection sampling, but the probability of rejection is low, making the average time complexity constant.
- **Space complexity**: $$O(1)$$
  - Only a few variables are used, and no additional space is required.

_Explanation source: [original post](https://leetcode.com/problems/implement-rand10-using-rand7/solutions/6370182/)_

```java
import java.util.*;

public class Solution0470_ImplementRand10UsingRand7_Approach1 extends SolBase {
    public int rand10() {
        int val1 = rand7();
        int val2 = rand7();
        while(val1 == 7) 
            val1 = rand7();
        while(val2 > 5)
            val2 = rand7();
        return val1 < 4 ? val2 : val2 + 5;
    }
}
```

### 💡 Approach 2: Java Solution 100% Beats — [`Solution0470_ImplementRand10UsingRand7_Approach2.java`](./Solution0470_ImplementRand10UsingRand7_Approach2.java)

```java
import java.util.*;

public class Solution0470_ImplementRand10UsingRand7_Approach2 extends SolBase {
    
    public int rand10() {
      
        int column = rand7();
        int row = rand7();

        int val = (column) + (row - 1) * 7; 
        
        if (val <= 40) {
            return (val - 1) % 10 + 1; 
        } else {
            return rand10();  
        }
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0470_ImplementRand10UsingRand7_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0470_implement_rand10_using_rand7/java/Solution0470_ImplementRand10UsingRand7_Approach1Test.java)
- [`Solution0470_ImplementRand10UsingRand7_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0470_implement_rand10_using_rand7/java/Solution0470_ImplementRand10UsingRand7_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
