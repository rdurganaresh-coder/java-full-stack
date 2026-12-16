<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2767 — Partition String Into Minimum Beautiful Substrings

### *Dynamic Programming · Hash Table, String, Dynamic Programming, Backtracking*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2767** | 🟡 Medium | Hash Table, String, Dynamic Programming, Backtracking | [`Solution2767_PartitionStringIntoMinimumBeautifulSubstrings.java`](./Solution2767_PartitionStringIntoMinimumBeautifulSubstrings.java) | [Open Problem](https://leetcode.com/problems/partition-string-into-minimum-beautiful-substrings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a binary string `s`, partition the string into one or more **substrings** such that each substring is **beautiful**.

A string is **beautiful** if:

  * It doesn't contain leading zeros.
  * It's the **binary** representation of a number that is a power of `5`.



Return _the**minimum** number of substrings in such partition. _If it is impossible to partition the string `s` into beautiful substrings, return `-1`.

A **substring** is a contiguous sequence of characters in a string.

**Example 1:**
    
    
    **Input:** s = "1011"
    **Output:** 2
    **Explanation:** We can paritition the given string into ["101", "1"].
    - The string "101" does not contain leading zeros and is the binary representation of integer 5^1 = 5.
    - The string "1" does not contain leading zeros and is the binary representation of integer 5^0 = 1.
    It can be shown that 2 is the minimum number of beautiful substrings that s can be partitioned into.
    

**Example 2:**
    
    
    **Input:** s = "111"
    **Output:** 3
    **Explanation:** We can paritition the given string into ["1", "1", "1"].
    - The string "1" does not contain leading zeros and is the binary representation of integer 5^0 = 1.
    It can be shown that 3 is the minimum number of beautiful substrings that s can be partitioned into.
    

**Example 3:**
    
    
    **Input:** s = "0"
    **Output:** -1
    **Explanation:** We can not partition the given string into beautiful substrings.
    

**Constraints:**

  * `1 <= s.length <= 15`
  * `s[i]` is either `'0'` or `'1'`.

---

## ☕ Java Solutions

### 💡 Approach 1: JAVA SOLUTION — [`Solution2767_PartitionStringIntoMinimumBeautifulSubstrings.java`](./Solution2767_PartitionStringIntoMinimumBeautifulSubstrings.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Split an string/array into multiple sections,
can apply a `O(n^2)` dp,
`dp[i]` is the result for `i` first elements.
<br>

**Explanation**

If `s[i], s[i+1]..s[j]` is pow of 5,
then `dp[j + 1] = min(dp[j + 1], dp[i] + 1)`
where `dp[j]` means the minimum partition for `j` first letters.

To check if `cur` value is pow of 5,
we can check if `15625 % cur == 0`,
where `15625` is the biggest pow of 5 with 15 bits.
<br>

**Complexity**

Time `O(n^2)`
Space `O(n)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/partition-string-into-minimum-beautiful-substrings/solutions/3737219/)_

```java
import java.util.*;

public class Solution2767_PartitionStringIntoMinimumBeautifulSubstrings {
    private int solve(String s, int start, int end, int dp[][]) {
        if(s.charAt(start) == '0') return Integer.MAX_VALUE;
        
        if(dp[start][end] != -1) return dp[start][end];
        
        String str = s.substring(start,end+1);
        int num = Integer.parseInt(str,2); 
        if(isPowerOfFive(num)) return 1;

        int res = Integer.MAX_VALUE;
        for(int i = start;i<end;i++){
            int a = solve(s,start,i,dp);
            int b = solve(s,i+1,end,dp); 
            if(a!=Integer.MAX_VALUE && b!= Integer.MAX_VALUE) {
                res = Math.min(res,a+b);
            }
        }
        return dp[start][end] = res;
    }

    private boolean isPowerOfFive(int n) {
        while(n%5 == 0) {
            n/=5;
        }
        return n == 1;
    }
    public int minimumBeautifulSubstrings(String s) {
        int n = s.length();
        int dp[][] = new int[n+1][n+1];
        Arrays.stream(dp).forEach(row->Arrays.fill(row,-1));
        int res = solve(s,0,n-1,dp);
        return  res == Integer.MAX_VALUE ? -1 : res; 
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2767_PartitionStringIntoMinimumBeautifulSubstringsTest.java`](../../../../../../test/java/leetcode/dp/lc_2767_partition_string_into_minimum_beautiful_substrings/java/Solution2767_PartitionStringIntoMinimumBeautifulSubstringsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
