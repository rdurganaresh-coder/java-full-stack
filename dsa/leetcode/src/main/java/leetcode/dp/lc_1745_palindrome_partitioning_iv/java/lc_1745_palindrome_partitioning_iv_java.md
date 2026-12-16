<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1745 — Palindrome Partitioning IV

### *Dynamic Programming · String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1745** | 🔴 Hard | String, Dynamic Programming | [`Solution1745_PalindromePartitioningIv.java`](./Solution1745_PalindromePartitioningIv.java) | [Open Problem](https://leetcode.com/problems/palindrome-partitioning-iv/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, return `true` _if it is possible to split the string_ `s` _into three**non-empty** palindromic substrings. Otherwise, return _`false`.​​​​​

A string is said to be palindrome if it the same string when reversed.

**Example 1:**
    
    
    **Input:** s = "abcbdd"
    **Output:** true
    **Explanation:** "abcbdd" = "a" + "bcb" + "dd", and all three substrings are palindromes.
    

**Example 2:**
    
    
    **Input:** s = "bcbddxy"
    **Output:** false
    **Explanation:** s cannot be split into 3 palindromes.
    

**Constraints:**

  * `3 <= s.length <= 2000`
  * `s`​​​​​​ consists only of lowercase English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Same as Palindrome partition 3.Easy Recursion — [`Solution1745_PalindromePartitioningIv.java`](./Solution1745_PalindromePartitioningIv.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

The length of the string is 2000, it indicates that an O(N^2) solution could pass easily
Firstly, use O(N^2) to build a palindrom quick look-up table

This quick look-up table will tell us, if substring[i, j] is a palindrome in O(1)
(We could use DP to do that) For the problem if substring[i, j] is palindrome:

If char(i) == char(j), we can reduce the problem to a subproblem "if substring[i + 1, j - 1] is palindrome"
If char(i) != char(j), simply set it to false

Next, use O(N^2) to iterate every mid part substring
We can now check, if left, mid and right are all palindrom, and return true.

**Complexity**

- Time complexity: $$O(n^2)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(n + n^2)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/palindrome-partitioning-iv/solutions/5397782/)_

```java
import java.util.*;

public class Solution1745_PalindromePartitioningIv {
    public boolean checkPartitioning(String s) {
        n = s.length(); memPartitions = new Boolean[n][n+1]; //k 1 based
        markPalindromes = new boolean[n][n];
        int k = 3;
        detectPalindromes(s);
        return partitionPossible(0,k,s);
    }
    Boolean[][] memPartitions; int n;
    boolean[][] markPalindromes;
    boolean partitionPossible(int start, int k, String s){
        if(k==0) return start >= n;
        if (memPartitions[start][k]!=null) return memPartitions[start][k];

        boolean partition = false;
        for(int middle=start; middle<=n-k; middle++){//early stop , before k letters
            boolean currPartition = markPalindromes[start][middle] &&
                    partitionPossible(middle+1, k-1,s); //explore this way
            partition = partition || currPartition; //check if any way can palindrome partition into 3 parts
        }
        return memPartitions[start][k] = partition;
    }
    private void detectPalindromes(String s){//constant time palindrome lookup table
        for (int l = 1; l <= n; l++) {
            for (int i = 0; i <= n-l; i++) {
                int j = i + l - 1;
                if (i==j) markPalindromes[i][j] = true;
                else markPalindromes[i][j] = (s.charAt(i) == s.charAt(j) && (l <= 2 || markPalindromes[i + 1][j - 1]));
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1745_PalindromePartitioningIvTest.java`](../../../../../../test/java/leetcode/dp/lc_1745_palindrome_partitioning_iv/java/Solution1745_PalindromePartitioningIvTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
