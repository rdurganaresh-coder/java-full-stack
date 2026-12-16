<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #728 — Self Dividing Numbers

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#728** | 🟢 Easy | Math | [`Solution0728_SelfDividingNumbers_Approach1.java`](./Solution0728_SelfDividingNumbers_Approach1.java) · [`Solution0728_SelfDividingNumbers_Approach2.java`](./Solution0728_SelfDividingNumbers_Approach2.java) · [`Solution0728_SelfDividingNumbers_Approach3.java`](./Solution0728_SelfDividingNumbers_Approach3.java) | [Open Problem](https://leetcode.com/problems/self-dividing-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **self-dividing number** is a number that is divisible by every digit it contains.

  * For example, `128` is **a self-dividing number** because `128 % 1 == 0`, `128 % 2 == 0`, and `128 % 8 == 0`.



A **self-dividing number** is not allowed to contain the digit zero.

Given two integers `left` and `right`, return _a list of all the**self-dividing numbers** in the range_ `[left, right]` (both **inclusive**).

**Example 1:**
    
    
    **Input:** left = 1, right = 22
    **Output:** [1,2,3,4,5,6,7,8,9,11,12,15,22]
    

**Example 2:**
    
    
    **Input:** left = 47, right = 85
    **Output:** [48,55,66,77]
    

**Constraints:**

  * `1 <= left <= right <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0728_SelfDividingNumbers_Approach1.java`](./Solution0728_SelfDividingNumbers_Approach1.java)

```java
import java.util.*;

public class Solution0728_SelfDividingNumbers_Approach1 {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> ans = new ArrayList();
        for (int n = left; n <= right; ++n) {
            if (selfDividing(n)) {
                ans.add(n);
            }
        }
        return ans;
    }
    public boolean selfDividing(int n) {
        for (char c: String.valueOf(n).toCharArray()) {
            if (c == '0' || (n % (c - '0') > 0)) {
                return false;
            }
        }
        return true;
    }
    /*
    Alternate implementation of selfDividing:
    public boolean selfDividing(int n) {
        int x = n;
        while (x > 0) {
            int d = x % 10;
            if (d == 0 || (n % d) > 0) {
                return false;
            }
            x /= 10;
        }
        return true;
    */
}
```

### 💡 Approach 2: Simple Solutions in C++ / Java / Python / C — [`Solution0728_SelfDividingNumbers_Approach2.java`](./Solution0728_SelfDividingNumbers_Approach2.java)

#### 📝 Explanation

**🧠 Problem Simplification**

A **self-dividing number** is an integer that satisfies:

- It **does not contain digit 0**
- It is **divisible by each of its digits**

-> Example

Given two integers **left** and **right**, return **all self-dividing numbers** in that inclusive range.

---

**💡 Intuition**

For each number:

1. Extract each digit.
2. If digit = 0 → ❌ Not self-dividing.
3. If number % digit ≠ 0 → ❌ Not self-dividing.
4. Otherwise, → ✔ Add to result.

This is repeated for every number from `left` to `right`.

---

**🚀 Approach**

- Loop from `left` → `right`
- For each number:
  - Check all digits
  - Collect if valid

---

**📊 Complexity**

| Complexity | Value | Reason |
|-----------|--------|--------|
| **Time** | $O(n · d)$ | For each number, check its digits |
| **Space** | $O(n)$ | Resulting storage |

---

**💻 Code**

---

_Explanation source: [original post](https://leetcode.com/problems/self-dividing-numbers/solutions/7358559/)_

```java
import java.util.*;

public class Solution0728_SelfDividingNumbers_Approach2 {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> result = new ArrayList<>();

        while (left <= right) 
        {
            int num = left;
            boolean isSelfDividingNumber = true;
            while (num != 0) 
            {
                int digit = num % 10;
                num /= 10;

                if (digit == 0 || left % digit != 0) 
                {
                    isSelfDividingNumber = false;
                    break;
                }
            }
            if (isSelfDividingNumber)
                result.add(left);

            left++;
        }

        return result;
    }
}
```

### 💡 Approach 3: Super Easy Solution✅ — [`Solution0728_SelfDividingNumbers_Approach3.java`](./Solution0728_SelfDividingNumbers_Approach3.java)

#### 📝 Explanation

**Approach**

<!-- Describe your approach to solving the problem. -->
Make a boolean function to check the validity of a number .
Iterate over the given limit and use function in the condition.

**Complexity**

- Time complexity : O(N*M)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
- n is the range of numbers from left to right (inclusive).
- m is the average number of digits in the numbers within the range.

- Space complexity : O(N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/self-dividing-numbers/solutions/6547807/)_

```java
import java.util.*;

public class Solution0728_SelfDividingNumbers_Approach3 {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> res = new ArrayList<>();
        for(int i = left ; i<=right ; i++){
            if(self(i)){
                res.add(i);
            }
        }
        return res;
    }
    private boolean self(int num){
        int copy = num;
        while(num!=0){
            int rem = num%10;
            if(rem == 0){
                return false;
            }
            if(copy%rem!=0){
                return false;
            }
            num = num/10;
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0728_SelfDividingNumbers_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0728_self_dividing_numbers/java/Solution0728_SelfDividingNumbers_Approach1Test.java)
- [`Solution0728_SelfDividingNumbers_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0728_self_dividing_numbers/java/Solution0728_SelfDividingNumbers_Approach2Test.java)
- [`Solution0728_SelfDividingNumbers_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0728_self_dividing_numbers/java/Solution0728_SelfDividingNumbers_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
