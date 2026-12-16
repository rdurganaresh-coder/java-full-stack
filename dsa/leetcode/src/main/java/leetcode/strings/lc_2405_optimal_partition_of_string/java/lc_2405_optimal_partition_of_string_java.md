<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2405 — Optimal Partition of String

### *Strings · Hash Table, String, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2405** | 🟡 Medium | Hash Table, String, Greedy | [`Solution2405_OptimalPartitionOfString_Approach1.java`](./Solution2405_OptimalPartitionOfString_Approach1.java) · [`Solution2405_OptimalPartitionOfString_Approach2.java`](./Solution2405_OptimalPartitionOfString_Approach2.java) | [Open Problem](https://leetcode.com/problems/optimal-partition-of-string/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, partition the string into one or more **substrings** such that the characters in each substring are **unique**. That is, no letter appears in a single substring more than **once**.

Return _the**minimum** number of substrings in such a partition._

Note that each character should belong to exactly one substring in a partition.

**Example 1:**
    
    
    **Input:** s = "abacaba"
    **Output:** 4
    **Explanation:**
    Two possible partitions are ("a","ba","cab","a") and ("ab","a","ca","ba").
    It can be shown that 4 is the minimum number of substrings needed.
    

**Example 2:**
    
    
    **Input:** s = "ssssss"
    **Output:** 6
    **Explanation:** The only valid partition is ("s","s","s","s","s","s").
    

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `s` consists of only English lowercase letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Image Explanation - Set is all you need || Including Hints 🚀 — [`Solution2405_OptimalPartitionOfString_Approach1.java`](./Solution2405_OptimalPartitionOfString_Approach1.java)

#### 📝 Explanation

**Intuition**

**We should first determine, what is a substring based on this problem description..**
- The characters in each substring are unique. That is, no letter appears in a single substring more than once.

At first, we will start by adding characters to a substring. But when should we create a new substring?
Well, when we see the same character that's already present in the substring, we then start a new substring. Thus increment our count and repeat this process until we iterate over the entire string s.
<!-- Describe your first thoughts on how to solve this problem. -->

**Complexity**

- Time complexity: $$O(N)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(26) = O(1)$$
In worst case, we might need to store all 26 distinct characters into the hashset. But this is a constant value. So, space complexity is constant.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/optimal-partition-of-string/solutions/3376720/)_

```java
import java.util.*;

public class Solution2405_OptimalPartitionOfString_Approach1 {
    /**
     * Time Complexity: O(n) where n is the length of string s
     * - We iterate through the string once, performing constant time operations (HashSet operations) at each step
     * 
     * Space Complexity: O(k) where k is the size of the character set
     * - In the worst case, our HashSet could contain all unique characters from the input alphabet
     * - For ASCII, this is bounded by O(128), which is effectively O(1)
     * - For Unicode, this could be larger but still bounded by the alphabet size
     */
    public int partitionString(String s) {
        int subs = 1;                      // Start with 1 substring
        Set<Character> charSet = new HashSet<>();  // Track characters in current substring
        
        for(char ch: s.toCharArray()){
            if(!charSet.contains(ch)){     // If character not seen in current substring
                charSet.add(ch);           // Add to current substring
                continue;
            }
            
            // If character already in set, we need to start a new substring
            subs++;                        // Increment substring count
            charSet.clear();               // Clear the set for new substring
            charSet.add(ch);               // Add current character to new substring
        }
        
        return subs;  // Return the total number of substrings
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution2405_OptimalPartitionOfString_Approach2.java`](./Solution2405_OptimalPartitionOfString_Approach2.java)

```java
import java.util.*;

public class Solution2405_OptimalPartitionOfString_Approach2 {
    public int partitionString(String s) {
        Set<Character> set = new HashSet<>();
        int res = 1;
        for (char ch : s.toCharArray()) {
            if (set.contains(ch)) {
                set = new HashSet<>();
                res++;
            }
            set.add(ch);
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2405_OptimalPartitionOfString_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2405_optimal_partition_of_string/java/Solution2405_OptimalPartitionOfString_Approach1Test.java)
- [`Solution2405_OptimalPartitionOfString_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2405_optimal_partition_of_string/java/Solution2405_OptimalPartitionOfString_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
