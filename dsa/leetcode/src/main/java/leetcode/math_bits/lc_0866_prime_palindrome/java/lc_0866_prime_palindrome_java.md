<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #866 — Prime Palindrome

### *Bit Manipulation & Math · Math, Number Theory, Primality Test*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#866** | 🟡 Medium | Math, Number Theory, Primality Test | [`Solution0866_PrimePalindrome_Approach1.java`](./Solution0866_PrimePalindrome_Approach1.java) · [`Solution0866_PrimePalindrome_Approach2.java`](./Solution0866_PrimePalindrome_Approach2.java) | [Open Problem](https://leetcode.com/problems/prime-palindrome/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer n, return _the smallest**prime palindrome** greater than or equal to _`n`.

An integer is **prime** if it has exactly two divisors: `1` and itself. Note that `1` is not a prime number.

  * For example, `2`, `3`, `5`, `7`, `11`, and `13` are all primes.



An integer is a **palindrome** if it reads the same from left to right as it does from right to left.

  * For example, `101` and `12321` are palindromes.



The test cases are generated so that the answer always exists and is in the range `[2, 2 * 10^8]`.

**Example 1:**
    
    
    **Input:** n = 6
    **Output:** 7
    

**Example 2:**
    
    
    **Input:** n = 8
    **Output:** 11
    

**Example 3:**
    
    
    **Input:** n = 13
    **Output:** 101
    

**Constraints:**

  * `1 <= n <= 10^8`

---

## ☕ Java Solutions

### 💡 Approach 1: Basic Approach!!!!!!! — [`Solution0866_PrimePalindrome_Approach1.java`](./Solution0866_PrimePalindrome_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/prime-palindrome/solutions/6589654/)_

```java
import java.util.*;

public class Solution0866_PrimePalindrome_Approach1 {
    public int primePalindrome(int n) {
        if (n==2 || n==3 || n==5 || n==7 || n==11  ){ return n;}
        if(n>=31880255){ return 100030001; }
        int s=n+1;
        while (true) {
            if (palin(s) && isPrime(s)) {
                return s; 
            }
            s++;
            if (s > 2 && s % 2 == 0) {
                s++;
            }
        }
    }
    private boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false; 
            }
        }
        return true;
    }
    private boolean palin(int number) {
         int reversed = 0;
         int original = number;
        while (number != 0) {
            int digit = number % 10; 
            reversed = reversed * 10 + digit; 
            number /= 10; 
        }return original == reversed;
    }

}
```

### 💡 Approach 2: Just a little bit of try hard — [`Solution0866_PrimePalindrome_Approach2.java`](./Solution0866_PrimePalindrome_Approach2.java)

#### 📝 Explanation

**Intuition**

Stick to basic

**Approach**

Brute force

**Complexity**

- Time complexity:
No idea

- Space complexity:
No idea

_Explanation source: [original post](https://leetcode.com/problems/prime-palindrome/solutions/8642687/)_

```java
import java.util.*;

public class Solution0866_PrimePalindrome_Approach2 {
    public static boolean isPrime(int x) {
        if (x < 2) {
            return false;
        }
        for (int i = 2;i*i<=x;i++) {
            if (x%i == 0) {
                return false;
            }
        }
        return true;
    }
    public static boolean isPalindrome(int x) {
        String s = Integer.toString(x);
        for (int i = 0;i<s.length()/2;i++) {
            if (s.charAt(i) != s.charAt(s.length()-1-i)) {
                return false;
            }
        }
        return true;
    }
    public int primePalindrome(int n) {
        if (n >= 9989900) {
            return 100030001;
        }
        
        int ans = n;
        while (true) {
            if (isPrime(n) && isPalindrome(n)) {
                ans = n;
                break;
            }
            n++;
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0866_PrimePalindrome_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0866_prime_palindrome/java/Solution0866_PrimePalindrome_Approach1Test.java)
- [`Solution0866_PrimePalindrome_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0866_prime_palindrome/java/Solution0866_PrimePalindrome_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
