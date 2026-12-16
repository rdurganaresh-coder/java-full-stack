<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1542 — Find Longest Awesome Substring

### *Bit Manipulation & Math · Hash Table, String, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1542** | 🔴 Hard | Hash Table, String, Bit Manipulation | [`Solution1542_FindLongestAwesomeSubstring_Approach1.java`](./Solution1542_FindLongestAwesomeSubstring_Approach1.java) · [`Solution1542_FindLongestAwesomeSubstring_Approach2.java`](./Solution1542_FindLongestAwesomeSubstring_Approach2.java) · [`Solution1542_FindLongestAwesomeSubstring_Approach3.java`](./Solution1542_FindLongestAwesomeSubstring_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-longest-awesome-substring/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s`. An **awesome** substring is a non-empty substring of `s` such that we can make any number of swaps in order to make it a palindrome.

Return _the length of the maximum length**awesome substring** of_ `s`.

**Example 1:**
    
    
    **Input:** s = "3242415"
    **Output:** 5
    **Explanation:** "24241" is the longest awesome substring, we can form the palindrome "24142" with some swaps.
    

**Example 2:**
    
    
    **Input:** s = "12345678"
    **Output:** 1
    

**Example 3:**
    
    
    **Input:** s = "213123"
    **Output:** 6
    **Explanation:** "213123" is the longest awesome substring, we can form the palindrome "231132" with some swaps.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists only of digits.

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Java Solution || Beats 100% of Java Users .  — [`Solution1542_FindLongestAwesomeSubstring_Approach1.java`](./Solution1542_FindLongestAwesomeSubstring_Approach1.java)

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

_Explanation source: [original post](https://leetcode.com/problems/find-longest-awesome-substring/solutions/6843807/)_

```java
import java.util.*;

public class Solution1542_FindLongestAwesomeSubstring_Approach1 {
    public int longestAwesome(String s) {
        int n = s.length() ; 
        int rs = 0 ; 
        int len = (1<<10) ; 
        char[] chars = s.toCharArray() ; 
        int[] mask = new int[len] ;
        for( int i=0 ; i<len ; ++i ){
            mask[i] = n ; 
        }
        int curr = 0 ; 
        for( int i=0 ; i<n ; ++i ){
            int num = chars[i] - '0' ; 
            curr ^= ( 1 << num ) ; 
            if( curr == 0 || (curr&(curr-1)) == 0 ){
                rs = i+1 ; 
            }else {
                if( mask[curr] != -1 ){
                    rs = Math.max( rs , i - mask[curr] ) ; 
                }
                for( int j=0 ; j<=9 ; ++j ){
                    rs = Math.max( rs , i - mask[curr^(1<<j)] ) ; 
                }
            }
            if( mask[curr] == n ){
                mask[curr] = i ; 
            }
        }
        return rs ; 
    }
}
```

### 💡 Approach 2: Solution in Java — [`Solution1542_FindLongestAwesomeSubstring_Approach2.java`](./Solution1542_FindLongestAwesomeSubstring_Approach2.java)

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

_Explanation source: [original post](https://leetcode.com/problems/find-longest-awesome-substring/solutions/8534581/)_

```java
import java.util.*;

public class Solution1542_FindLongestAwesomeSubstring_Approach2 {
    public int longestAwesome(String s) {
        int n = s.length();
        int[] first = new int[1 << 10];
        Arrays.fill(first, n);
        first[0] = -1;

        int mask = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            int d = s.charAt(i) - '0';
            mask ^= (1 << d);

            ans = Math.max(ans, i - first[mask]);

            for (int b = 0; b < 10; b++) {
                ans = Math.max(ans, i - first[mask ^ (1 << b)]);
            }

            first[mask] = Math.min(first[mask], i);
        }
        return ans;
    }
}
```

### 💡 Approach 3: 1542. Find Longest Awesome Substring solution, Beats 98% in java — [`Solution1542_FindLongestAwesomeSubstring_Approach3.java`](./Solution1542_FindLongestAwesomeSubstring_Approach3.java)

```java
import java.util.*;

public class Solution1542_FindLongestAwesomeSubstring_Approach3 {
    public int longestAwesome(String s) {
        int n = s.length();
        int[] dp = new int[1 << 10]; 
        for (int i = 0; i < (1 << 10); i++) 
            dp[i] = n;
        dp[0] = -1; 

        int ans = 1; 
        int currentMask = 0; 

        for (int i = 0; i < n; i++) {
            int digit = s.charAt(i) - '0';
            currentMask ^= (1 << digit); 
            ans = Math.max(ans, i - dp[currentMask]);
            for (int k = 0; k < 10; k++) {
                int targetMask = currentMask ^ (1 << k);
                ans = Math.max(ans, i - dp[targetMask]);
            }
            if (dp[currentMask] == n) 
                dp[currentMask] = i;
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1542_FindLongestAwesomeSubstring_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1542_find_longest_awesome_substring/java/Solution1542_FindLongestAwesomeSubstring_Approach1Test.java)
- [`Solution1542_FindLongestAwesomeSubstring_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1542_find_longest_awesome_substring/java/Solution1542_FindLongestAwesomeSubstring_Approach2Test.java)
- [`Solution1542_FindLongestAwesomeSubstring_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1542_find_longest_awesome_substring/java/Solution1542_FindLongestAwesomeSubstring_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
