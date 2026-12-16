<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #1593 — Split a String Into the Max Number of Unique Substrings

### *Backtracking · Hash Table, String, Backtracking*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1593** | 🟡 Medium | Hash Table, String, Backtracking | [`Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach1.java`](./Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach1.java) · [`Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach2.java`](./Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach2.java) | [Open Problem](https://leetcode.com/problems/split-a-string-into-the-max-number-of-unique-substrings/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a string `s`, return _the maximum number of unique substrings that the given string can be split into_.

You can split string `s` into any list of **non-empty substrings** , where the concatenation of the substrings forms the original string. However, you must split the substrings such that all of them are **unique**.

A **substring** is a contiguous sequence of characters within a string.

**Example 1:**
    
    
    **Input:** s = "ababccc"
    **Output:** 5
    **Explanation** : One way to split maximally is ['a', 'b', 'ab', 'c', 'cc']. Splitting like ['a', 'b', 'a', 'b', 'c', 'cc'] is not valid as you have 'a' and 'b' multiple times.
    

**Example 2:**
    
    
    **Input:** s = "aba"
    **Output:** 2
    **Explanation** : One way to split maximally is ['a', 'ba'].
    

**Example 3:**
    
    
    **Input:** s = "aa"
    **Output:** 1
    **Explanation** : It is impossible to split the string any further.
    

**Constraints:**

  * `1 <= s.length <= 16`

  * `s` contains only lower case English letters.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach1.java`](./Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

- `Backtracking` approach: We try to split the string at every possible position and maintain a set of substrings that we\'ve already seen. If a new substring is not in the set, we add it to the set and continue exploring further splits.
- Maximizing the count: During the `backtracking`, we try to maximize the number of unique substrings, and once all possible splits are explored, we return the maximum count.

1. Start with an empty set to track substrings.
2. Recursively try every possible split and check if the current substring has been used before.
3. If it hasn\'t been used, add it to the set and recursively split the remaining part of the string.
4. Keep track of the maximum number of unique substrings.
5. Backtrack to explore other possibilities.
**Approach**

- `backtrack(start, seen)`: This function starts at index start and explores all possible substrings starting from that position.

    - For each possible `substring` from `s[start:end]`, if it\u2019s not in the `seen` set, we add it to the set and recursively check the next part of the string.
    - We calculate the maximum number of unique substrings by maximizing the number of splits in each recursive call.
    -   After exploring a path, we `backtrack` by **removing** the substring from the set so that other possibilities can be explored.
- **Base case**: When `start == len(s)`, it means we\'ve reached the end of the string and we can\'t split any further, so we return 0.

- Maximizing unique substrings: For each split, we try to maximize the number of splits and return the highest number of unique substrings.
> Thank you @uttam1098744 for correcting the time complexity.
**Complexity**

- Time complexity: $$O(N*2^N)$$
    1. Recursive Splitting ($$2^N$$):
        - For each char in the string, we can either start a new substring, or continue the current one. This gives us two choices for every char, leading to $$2^N$$ possible ways to split the string.
    2. Substring Creation ($$N$$):
        - For each partitioning configuration, we are creating substrings from the input string. Substring creation takes $$O(N)$$ time in each recursive step, where n is the length of the string.
        - At each recursion level, we try different "end" positions starting from a given "start" position, leading to n substring operations over the course of the recursion.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(N)$$
    - due to the recursive call stack and the space used by the seen set.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/split-a-string-into-the-max-number-of-unique-substrings/solutions/5944986/)_

```java
import java.util.*;

public class Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach1 {

    public int maxUniqueSplit(String s) {
        Set<String> seen = new HashSet<>();
        return backtrack(s, 0, seen);
    }

    private int backtrack(String s, int start, Set<String> seen) {
        // Base case: If we reach the end of the string, return 0 (no more substrings to add)
        if (start == s.length()) return 0;

        int maxCount = 0;

        // Try every possible substring starting from 'start'
        for (int end = start + 1; end <= s.length(); ++end) {
            String substring = s.substring(start, end);
            // If the substring is unique
            if (!seen.contains(substring)) {
                // Add the substring to the seen set
                seen.add(substring);
                // Recursively count unique substrings from the next position
                maxCount = Math.max(maxCount, 1 + backtrack(s, end, seen));
                // Backtrack: remove the substring from the seen set
                seen.remove(substring);
            }
        }
        return maxCount;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach2.java`](./Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach2.java)

```java
import java.util.*;

public class Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach2 {

    public int maxUniqueSplit(String s) {
        Set<String> seen = new HashSet<>();
        int[] maxCount = new int[1];
        backtrack(s, 0, seen, 0, maxCount);
        return maxCount[0];
    }

    private void backtrack(
        String s,
        int start,
        Set<String> seen,
        int count,
        int[] maxCount
    ) {
        // Prune: If the current count plus remaining characters can't exceed maxCount, return
        if (count + (s.length() - start) <= maxCount[0]) return;

        // Base case: If we reach the end of the string, update maxCount
        if (start == s.length()) {
            maxCount[0] = Math.max(maxCount[0], count);
            return;
        }

        // Try every possible substring starting from 'start'
        for (int end = start + 1; end <= s.length(); ++end) {
            String substring = s.substring(start, end);
            // If the substring is unique
            if (!seen.contains(substring)) {
                // Add the substring to the seen set
                seen.add(substring);
                // Recursively count unique substrings from the next position
                backtrack(s, end, seen, count + 1, maxCount);
                // Backtrack: remove the substring from the seen set
                seen.remove(substring);
            }
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1593_split_a_string_into_the_max_number_of_unique_substrings/java/Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach1Test.java)
- [`Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1593_split_a_string_into_the_max_number_of_unique_substrings/java/Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
