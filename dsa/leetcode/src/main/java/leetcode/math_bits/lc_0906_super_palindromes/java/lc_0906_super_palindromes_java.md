<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #906 — Super Palindromes

### *Bit Manipulation & Math · Math, String, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#906** | 🔴 Hard | Math, String, Enumeration | [`Solution0906_SuperPalindromes_Approach1.java`](./Solution0906_SuperPalindromes_Approach1.java) · [`Solution0906_SuperPalindromes_Approach2.java`](./Solution0906_SuperPalindromes_Approach2.java) | [Open Problem](https://leetcode.com/problems/super-palindromes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Let's say a positive integer is a **super-palindrome** if it is a palindrome, and it is also the square of a palindrome.

Given two positive integers `left` and `right` represented as strings, return _the number of**super-palindromes** integers in the inclusive range_ `[left, right]`.

**Example 1:**
    
    
    **Input:** left = "4", right = "1000"
    **Output:** 4
    **Explanation** : 4, 9, 121, and 484 are superpalindromes.
    Note that 676 is not a superpalindrome: 26 * 26 = 676, but 26 is not a palindrome.
    

**Example 2:**
    
    
    **Input:** left = "1", right = "2"
    **Output:** 1
    

**Constraints:**

  * `1 <= left.length, right.length <= 18`
  * `left` and `right` consist of only digits.
  * `left` and `right` cannot have leading zeros.
  * `left` and `right` represent integers in the range `[1, 10^18 - 1]`.
  * `left` is less than or equal to `right`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0906_SuperPalindromes_Approach1.java`](./Solution0906_SuperPalindromes_Approach1.java)

```java
import java.util.*;

public class Solution0906_SuperPalindromes_Approach1 {
    public int superpalindromesInRange(String sL, String sR) {
        long L = Long.valueOf(sL);
        long R = Long.valueOf(sR);
        int MAGIC = 100000;
        int ans = 0;

        // count odd length;
        for (int k = 1; k < MAGIC; ++k) {
            StringBuilder sb = new StringBuilder(Integer.toString(k));
            for (int i = sb.length() - 2; i >= 0; --i)
                sb.append(sb.charAt(i));
            long v = Long.valueOf(sb.toString());
            v *= v;
            if (v > R) break;
            if (v >= L && isPalindrome(v)) ans++;
        }

        // count even length;
        for (int k = 1; k < MAGIC; ++k) {
            StringBuilder sb = new StringBuilder(Integer.toString(k));
            for (int i = sb.length() - 1; i >= 0; --i)
                sb.append(sb.charAt(i));
            long v = Long.valueOf(sb.toString());
            v *= v;
            if (v > R) break;
            if (v >= L && isPalindrome(v)) ans++;
        }

        return ans;
    }

    public boolean isPalindrome(long x) {
        return x == reverse(x);
    }

    public long reverse(long x) {
        long ans = 0;
        while (x > 0) {
            ans = 10 * ans + x % 10;
            x /= 10;
        }

        return ans;
    }
}
```

### 💡 Approach 2: Super Palindromes — [`Solution0906_SuperPalindromes_Approach2.java`](./Solution0906_SuperPalindromes_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Instead of checking every number in the range [left, right], which is too large, we can generate palindromic roots and square them. If the square is also a palindrome and lies in the range, it is a super-palindrome.-->

**Approach**

<!-- Parse left and right as long integers: L and R.

Generate palindromes p up to 10^9:
Construct odd-length palindromes: "123" → "12321".
Construct even-length palindromes: "123" → "123321".

For each palindrome p:
Compute p^2.
If p^2 is in [L, R] and is a palindrome, increment the count.
Return the count. -->

**Complexity**

- Time complexity:
<!-- O(n)-->

- Space complexity:
<!-- O(logn) -->

_Explanation source: [original post](https://leetcode.com/problems/super-palindromes/solutions/7226084/)_

```java
import java.util.*;

public class Solution0906_SuperPalindromes_Approach2 {
    static List<Long> palindromes = new ArrayList<>();
    public int superpalindromesInRange(String left, String right) {

        if(palindromes.size() == 0)
            getPalindromes(1, (long)1e18 - 1);

        int ans = 0;
        long low = Long.parseLong(left), high = Long.parseLong(right);
        for(long x:palindromes){
            if(x >= low && x <= high)
                ans++;
        }

        return ans;
    }

    public static void getPalindromes(long left, long right) {

        int low =  (int) Math.ceil(Math.sqrt(left));
        int high = (int) Math.floor(Math.sqrt(right));

        int n = Integer.toString(high).length();
    
        palindromes.add(9L);
        
        StringBuilder s = new StringBuilder();
        dfs(low, high, n, s);
        for(char c = '0'; c <= '2'; ++c){
            s.append(c);
            dfs(low, high, n, s);
            s.deleteCharAt(s.length() - 1);
        }
    }

    static void dfs(int low, int high, int n, StringBuilder s){
       
        if(s.length() > n) return;

        if(s.length() > 0 && s.charAt(0) != '0'){
            long x = Long.parseLong(s.toString());
            if(x > high) return;
            if(x >= low && isPalindrome(x * x))
                palindromes.add(x * x);
        }

        for(char c = '0'; c <= '2'; ++c){
            s.insert(0, c);
            s.append(c);
            dfs(low, high, n, s);
            s.deleteCharAt(0);
            s.deleteCharAt(s.length() - 1);
        }

    }

    static boolean isPalindrome(long x){
        String s = Long.toString(x);
        int left = 0, right = s.length() - 1;
        while(left < right){
            if(s.charAt(left++) != s.charAt(right--))
                return false;
        }

        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0906_SuperPalindromes_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0906_super_palindromes/java/Solution0906_SuperPalindromes_Approach1Test.java)
- [`Solution0906_SuperPalindromes_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0906_super_palindromes/java/Solution0906_SuperPalindromes_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
