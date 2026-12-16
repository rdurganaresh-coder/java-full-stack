<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2522 — Partition String Into Substrings With Values at Most K

### *Dynamic Programming · String, Dynamic Programming, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2522** | 🟡 Medium | String, Dynamic Programming, Greedy | [`Solution2522_PartitionStringIntoSubstringsWithValuesAtMostK.java`](./Solution2522_PartitionStringIntoSubstringsWithValuesAtMostK.java) | [Open Problem](https://leetcode.com/problems/partition-string-into-substrings-with-values-at-most-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` consisting of digits from `1` to `9` and an integer `k`.

A partition of a string `s` is called **good** if:

  * Each digit of `s` is part of **exactly** one substring.
  * The value of each substring is less than or equal to `k`.



Return _the**minimum** number of substrings in a **good** partition of_ `s`. If no **good** partition of `s` exists, return `-1`.

**Note** that:

  * The **value** of a string is its result when interpreted as an integer. For example, the value of `"123"` is `123` and the value of `"1"` is `1`.
  * A **substring** is a contiguous sequence of characters within a string.



**Example 1:**
    
    
    **Input:** s = "165462", k = 60
    **Output:** 4
    **Explanation:** We can partition the string into substrings "16", "54", "6", and "2". Each substring has a value less than or equal to k = 60.
    It can be shown that we cannot partition the string into less than 4 substrings.
    

**Example 2:**
    
    
    **Input:** s = "238182", k = 5
    **Output:** -1
    **Explanation:** There is no good partition for this string.
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s[i]` is a digit from `'1'` to `'9'`.
  * `1 <= k <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Mohan's Solution 🔥|| Greedy String Building — [`Solution2522_PartitionStringIntoSubstringsWithValuesAtMostK.java`](./Solution2522_PartitionStringIntoSubstringsWithValuesAtMostK.java)

#### 📝 Explanation

**Intuition**

We are given a numeric string `s` and an integer `k`.
The goal is to split the string into the **minimum number of substrings** such that
each substring interpreted as a number is **less than or equal to k**.

Key idea:
- Build numbers gradually from left to right.
- If appending the next digit makes the number greater than `k`, we must start a new partition.
- This greedy approach ensures we create the **minimum number of partitions**.

---

**Approach**

1. Use a `StringBuilder` to construct the current number.
2. Traverse the string character by character.
3. Convert the character to a digit:
   - If the digit itself is greater than `k`, it is impossible → return `-1`.
4. Append the digit to the current substring.
5. If the resulting number becomes greater than `k`:
   - Increase partition count.
   - Start a new substring with the current digit.
6. Continue until the entire string is processed.
7. Return `count + 1` because the last segment is also a partition.

---

**Complexity**

- Time complexity: O(n)
  We traverse the string once and perform constant operations.

- Space complexity: O(n)
  Used by the `StringBuilder` to store the current substring.

---

_Explanation source: [original post](https://leetcode.com/problems/partition-string-into-substrings-with-values-at-most-k/solutions/7627226/)_

```java
import java.util.*;

public class Solution2522_PartitionStringIntoSubstringsWithValuesAtMostK {
    private boolean isOk(StringBuilder sb,int k){
        return Long.parseLong(sb.toString())<=k;
    }
    public int minimumPartition(String s, int k) {
        int count=0,pos=0;
        StringBuilder sb=new StringBuilder();
        for(char ch:s.toCharArray()){
             if((ch-'0')>k)return -1;
             else if(!isOk(sb.append(ch),k)){
                count++;
                sb.delete(0,sb.length()-1);
            }
        }
        return count+1;

    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2522_PartitionStringIntoSubstringsWithValuesAtMostKTest.java`](../../../../../../test/java/leetcode/dp/lc_2522_partition_string_into_substrings_with_values_at_most_k/java/Solution2522_PartitionStringIntoSubstringsWithValuesAtMostKTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
