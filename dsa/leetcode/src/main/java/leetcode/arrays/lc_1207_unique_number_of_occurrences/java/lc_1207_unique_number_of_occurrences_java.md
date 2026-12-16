<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1207 — Unique Number of Occurrences

### *Arrays, Hashing & Greedy · Array, Hash Table*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1207** | 🟢 Easy | Array, Hash Table | [`Solution1207_UniqueNumberOfOccurrences_Approach1.java`](./Solution1207_UniqueNumberOfOccurrences_Approach1.java) · [`Solution1207_UniqueNumberOfOccurrences_Approach2.java`](./Solution1207_UniqueNumberOfOccurrences_Approach2.java) | [Open Problem](https://leetcode.com/problems/unique-number-of-occurrences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `arr`, return `true` _if the number of occurrences of each value in the array is**unique** or _`false` _otherwise_.

**Example 1:**
    
    
    **Input:** arr = [1,2,2,1,1,3]
    **Output:** true
    **Explanation:** The value 1 has 3 occurrences, 2 has 2 and 3 has 1. No two values have the same number of occurrences.

**Example 2:**
    
    
    **Input:** arr = [1,2]
    **Output:** false
    

**Example 3:**
    
    
    **Input:** arr = [-3,0,1,-3,1,1,1,-3,10,0]
    **Output:** true
    

**Constraints:**

  * `1 <= arr.length <= 1000`
  * `-1000 <= arr[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: 😼 2 Approaches | 0ms in Java | Frequency Array — [`Solution1207_UniqueNumberOfOccurrences_Approach1.java`](./Solution1207_UniqueNumberOfOccurrences_Approach1.java)

#### 📝 Explanation

**Intuition**

Since the constraints are low we can use a frequency array to track the number of occurences for each num. Then check if there are any duplicates using a HashSet. This second check, however, requires 2001 iterations. We can optimize this by keeping track of all unique numbers seen via either an ArrayList or, like in my snippet, an additional array.

**Frequency Array + HashSet (2ms)**

**Optimized Frequency Array (0ms)**

_Explanation source: [original post](https://leetcode.com/problems/unique-number-of-occurrences/solutions/8576658/)_

```java
import java.util.*;

public class Solution1207_UniqueNumberOfOccurrences_Approach1 {
    public boolean uniqueOccurrences(int[] arr) {
        int[] freq = new int[2001];
        for(int c : arr) {
            freq[c+1000]++;
        }
        HashSet<Integer> f = new HashSet<>();
        for(int c : freq) {
            if(c == 0) continue;
            if(!f.add(c)) return false;
        }
        return true;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution1207_UniqueNumberOfOccurrences_Approach2.java`](./Solution1207_UniqueNumberOfOccurrences_Approach2.java)

```java
import java.util.*;

public class Solution1207_UniqueNumberOfOccurrences_Approach2 {
    public boolean uniqueOccurrences(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int n: arr)
            map.put(n, map.getOrDefault(n, 0) + 1);

        Set<Integer> set = new HashSet<>();
        for(int n: map.keySet()){
            if(set.contains(map.get(n)))
                return false;
            set.add(map.get(n));    
        } 
        return true;   
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1207_UniqueNumberOfOccurrences_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1207_unique_number_of_occurrences/java/Solution1207_UniqueNumberOfOccurrences_Approach1Test.java)
- [`Solution1207_UniqueNumberOfOccurrences_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1207_unique_number_of_occurrences/java/Solution1207_UniqueNumberOfOccurrences_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
