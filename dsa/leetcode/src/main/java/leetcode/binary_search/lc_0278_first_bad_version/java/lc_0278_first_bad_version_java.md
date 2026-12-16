<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #278 — First Bad Version

### *Binary Search · Binary Search, Interactive*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#278** | 🟢 Easy | Binary Search, Interactive | [`Solution0278_FirstBadVersion.java`](./Solution0278_FirstBadVersion.java) | [Open Problem](https://leetcode.com/problems/first-bad-version/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are a product manager and currently leading a team to develop a new product. Unfortunately, the latest version of your product fails the quality check. Since each version is developed based on the previous version, all the versions after a bad version are also bad.

Suppose you have `n` versions `[1, 2, ..., n]` and you want to find out the first bad one, which causes all the following ones to be bad.

You are given an API `bool isBadVersion(version)` which returns whether `version` is bad. Implement a function to find the first bad version. You should minimize the number of calls to the API.

**Example 1:**
    
    
    **Input:** n = 5, bad = 4
    **Output:** 4
    **Explanation:**
    call isBadVersion(3) -> false
    call isBadVersion(5) -> true
    call isBadVersion(4) -> true
    Then 4 is the first bad version.
    

**Example 2:**
    
    
    **Input:** n = 1, bad = 1
    **Output:** 1
    

**Constraints:**

  * `1 <= bad <= n <= 2^31 - 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Solution 🔥|| HandWritten Notes++ 😎 2 Approaches|| Java, C++, Python — [`Solution0278_FirstBadVersion.java`](./Solution0278_FirstBadVersion.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

<!-- Describe your approach to solving the problem. -->
The code uses a binary search algorithm to find the first bad version of a software.

**Complexity**

- Time complexity: $$O(logn)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**If you like the solution then please upvote me it gives me encouragement to do more...........**

_Explanation source: [original post](https://leetcode.com/problems/first-bad-version/solutions/3112480/)_

```java
import java.util.*;

public class Solution0278_FirstBadVersion extends VersionControl {
    public int firstBadVersion(int n) {
        int l=0,h=n;
        while(l<=h){
            int mid = l+(h-l)/2;
            if(isBadVersion(mid)) h = mid-1;
            else l = mid+1;
        }
        return l;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0278_FirstBadVersionTest.java`](../../../../../../test/java/leetcode/binary_search/lc_0278_first_bad_version/java/Solution0278_FirstBadVersionTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
