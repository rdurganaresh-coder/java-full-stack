<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2515 — Shortest Distance to Target String in a Circular Array

### *Strings · Array, String*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2515** | 🟢 Easy | Array, String | [`Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach1.java`](./Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach1.java) · [`Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach2.java`](./Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach2.java) · [`Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach3.java`](./Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/shortest-distance-to-target-string-in-a-circular-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** **circular** string array `words` and a string `target`. A **circular array** means that the array's end connects to the array's beginning.

  * Formally, the next element of `words[i]` is `words[(i + 1) % n]` and the previous element of `words[i]` is `words[(i - 1 + n) % n]`, where `n` is the length of `words`.



Starting from `startIndex`, you can move to either the next word or the previous word with `1` step at a time.

Return _the**shortest** distance needed to reach the string_ `target`. If the string `target` does not exist in `words`, return `-1`.

**Example 1:**
    
    
    **Input:** words = ["hello","i","am","leetcode","hello"], target = "hello", startIndex = 1
    **Output:** 1
    **Explanation:** We start from index 1 and can reach "hello" by
    - moving 3 units to the right to reach index 4.
    - moving 2 units to the left to reach index 4.
    - moving 4 units to the right to reach index 0.
    - moving 1 unit to the left to reach index 0.
    The shortest distance to reach "hello" is 1.
    

**Example 2:**
    
    
    **Input:** words = ["a","b","leetcode"], target = "leetcode", startIndex = 0
    **Output:** 1
    **Explanation:** We start from index 0 and can reach "leetcode" by
    - moving 2 units to the right to reach index 2.
    - moving 1 unit to the left to reach index 2.
    The shortest distance to reach "leetcode" is 1.

**Example 3:**
    
    
    **Input:** words = ["i","eat","leetcode"], target = "ate", startIndex = 0
    **Output:** -1
    **Explanation:** Since "ate" does not exist in words, we return -1.
    

**Constraints:**

  * `1 <= words.length <= 100`
  * `1 <= words[i].length <= 100`
  * `words[i]` and `target` consist of only lowercase English letters.
  * `0 <= startIndex < words.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach1.java`](./Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach1.java)

```java
import java.util.*;

public class Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach1 {

    public int closestTarget(String[] words, String target, int startIndex) {
        int ans = words.length;
        int n = words.length;

        for (int i = 0; i < n; ++i) {
            if (words[i].equals(target)) {
                int dist = Math.abs(i - startIndex);
                ans = Math.min(ans, Math.min(dist, n - dist));
            }
        }

        return ans < n ? ans : -1;
    }
}
```

### 💡 Approach 2: Modular Arithmetic | Beats 100% — [`Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach2.java`](./Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The array of words is circular, meaning:
* After the last index we go back to index `0`.
* Before index `0` we go to index `n-1`.

So from `startIndex` we can move in two directions:
1. Clockwise (right)
2. Anti-clockwise (left)

Our goal is to reach the nearest index containing `target` with minimum steps.

So the idea is simple:
* Start from `startIndex`
* Move step by step in both directions
* Stop when we encounter the `target`
* Track the minimum number of steps required

**Complexity**

- Time Complexity:  O(n)
- Space Complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/shortest-distance-to-target-string-in-a-circular-array/solutions/7915530/)_

```java
import java.util.*;

public class Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach2 {
    public int closestTarget(String[] words, String target, int startIndex) {
        int n = words.length;
        int ans = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            if (words[i].equals(target)) {
                int clockwise = (i - startIndex + n) % n;
                int anticlockwise = (startIndex - i + n) % n;
                ans = Math.min(ans, Math.min(clockwise, anticlockwise));
            }
        }

        return ans == Integer.MAX_VALUE ? -1 : ans;
    }
}
```

### 💡 Approach 3: ✔️ You don't understand? You'll understand NOW! ✔️ — [`Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach3.java`](./Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach3.java)

#### 📝 Explanation

> Important: When solving logical problems, especially on LeetCode, it is extremely important to understand every detail of the condition and keep all the necessary information in memory throughout the solution. This is the key to finding the right approach.

---

**Shortest Distance to Target String in a Circular Array**

We have an array that loops around — the last element connects back to the first. We start at a given index, and we can move one step left or right at a time. The goal is to find the shortest number of steps to reach any occurrence of a target string. If the target isn’t in the array at all, we return -1.

The key insight: For any position where the target appears, the distance from our start is the smaller of two numbers:

· The direct linear distance (|startIndex - i|), and
· The distance going the other way around the circle (n - |startIndex - i|).

Imagine a circular track with numbered stations. You’re at station startIndex, and there are several stations where the target is located. You can run clockwise or counterclockwise. The shortest distance to any target station is just the minimum of those two directions, taken over all target stations.

So the problem reduces to: find all indices i where words[i] equals target, compute the circular distance for each, and keep the smallest one. No complicated search, no simulation of moves — just a single pass through the array.

---

**EXAMPLES**

**Example 1**

words = ["hello","i","am","leetcode","hello"], target = "hello", startIndex = 1
Target appears at indices 0 and 4.

· For index 0: direct = |1-0| = 1, wrap = 5-1 = 4 → circular = 1
· For index 4: direct = |1-4| = 3, wrap = 5-3 = 2 → circular = 2
  Shortest = 1 ✅

**Example 2**

words = ["a","b","leetcode"], target = "leetcode", startIndex = 0
Target at index 2.

· direct = |0-2| = 2, wrap = 3-2 = 1 → circular = 1 ✅

**Example 3**

words = ["i","eat","leetcode"], target = "ate", startIndex = 0
Target not present → return -1 ✅

---

**LINE‑BY‑LINE EXPLANATION OF THE CODE**

---

---

_Explanation source: [original post](https://leetcode.com/problems/shortest-distance-to-target-string-in-a-circular-array/solutions/7920358/)_

```java
import java.util.*;

public class Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach3 {
    public int closestTarget(String[] words, String target, int startIndex) {
        // Get the length of the circular array
        int n = words.length;
    
        // Start with the largest possible distance.
        // Any real distance will be smaller, so the first update will work.
        int minDist = Integer.MAX_VALUE;
        
        // Scan every index in the array
        for (int i = 0; i < n; i++) {
            // Check if the current word matches the target
            if (words[i].equals(target)) {  
                // Direct linear distance (no wrap)
                int direct = Math.abs(startIndex - i);
                // Distance going the other way around the circle
                int wrapAround = n - direct;
                // The true circular distance is the shorter of the two
                int res = Math.min(direct, wrapAround);
                // Keep the smallest distance found so far
                minDist = Math.min(minDist, res);
           }
        }
        
        // If minDist was never updated, target is not in words → return -1
        // Otherwise return the shortest distance
        return minDist == Integer.MAX_VALUE ? -1 : minDist;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2515_shortest_distance_to_target_string_in_a_circular_array/java/Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach1Test.java)
- [`Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2515_shortest_distance_to_target_string_in_a_circular_array/java/Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach2Test.java)
- [`Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2515_shortest_distance_to_target_string_in_a_circular_array/java/Solution2515_ShortestDistanceToTargetStringInACircularArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
