<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1016 — Binary String With Substrings Representing 1 To N

### *Sliding Window & Two Pointers · Hash Table, String, Bit Manipulation, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1016** | 🟡 Medium | Hash Table, String, Bit Manipulation, Sliding Window | [`Solution1016_BinaryStringWithSubstringsRepresenting1ToN_Approach1.java`](./Solution1016_BinaryStringWithSubstringsRepresenting1ToN_Approach1.java) · [`Solution1016_BinaryStringWithSubstringsRepresenting1ToN_Approach2.java`](./Solution1016_BinaryStringWithSubstringsRepresenting1ToN_Approach2.java) | [Open Problem](https://leetcode.com/problems/binary-string-with-substrings-representing-1-to-n/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a binary string `s` and a positive integer `n`, return `true` _if the binary representation of all the integers in the range_`[1, n]`_are**substrings** of _`s` _, or_`false` _otherwise_.

A **substring** is a contiguous sequence of characters within a string.

**Example 1:**
    
    
    **Input:** s = "0110", n = 3
    **Output:** true
    

**Example 2:**
    
    
    **Input:** s = "0110", n = 4
    **Output:** false
    

**Constraints:**

  * `1 <= s.length <= 1000`
  * `s[i]` is either `'0'` or `'1'`.
  * `1 <= n <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: 100 % beats with proof || simple for loop || java || easy  || upvote if it helps — [`Solution1016_BinaryStringWithSubstringsRepresenting1ToN_Approach1.java`](./Solution1016_BinaryStringWithSubstringsRepresenting1ToN_Approach1.java)

```java
import java.util.*;

public class Solution1016_BinaryStringWithSubstringsRepresenting1ToN_Approach1 {
    public boolean queryString(String s, int n) {
        for(int i = 1 ; i <= n ;i++){
            String str = Integer.toBinaryString(i);
            if(!s.contains(str)){
                return false;
            }
        }
        return true;
    }
}
```

### 💡 Approach 2: Simple JAVA Solution Beats 100% — [`Solution1016_BinaryStringWithSubstringsRepresenting1ToN_Approach2.java`](./Solution1016_BinaryStringWithSubstringsRepresenting1ToN_Approach2.java)

#### 📝 Explanation

**Intuition**

convert each no from the range 1 to n to a binary string and check if it is a substring of the original string

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
O(N)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/binary-string-with-substrings-representing-1-to-n/solutions/7284153/)_

```java
import java.util.*;

public class Solution1016_BinaryStringWithSubstringsRepresenting1ToN_Approach2 {
    public boolean queryString(String s, int n) {
        for(int i=1;i<=n;i++){
            String bin = Integer.toBinaryString(i);
            if(!s.contains(bin)){
                return false;
            }
        }
        return true;
    }
    // public boolean isSubs(String temp,String s){
    //     //boolean res = true;
    //     if(temp.length()>s.length()) return false;
    //     int i = 0;
    //     int j = temp.length();
    //     while(j<s.length()){
    //         if(!temp.equals(s.substring(i,j))){
    //             return false;
    //         }
    //         i++;
    //         j++;
    //     }
    //     return true;


    // }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1016_BinaryStringWithSubstringsRepresenting1ToN_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1016_binary_string_with_substrings_representing_1_to_n/java/Solution1016_BinaryStringWithSubstringsRepresenting1ToN_Approach1Test.java)
- [`Solution1016_BinaryStringWithSubstringsRepresenting1ToN_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1016_binary_string_with_substrings_representing_1_to_n/java/Solution1016_BinaryStringWithSubstringsRepresenting1ToN_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
