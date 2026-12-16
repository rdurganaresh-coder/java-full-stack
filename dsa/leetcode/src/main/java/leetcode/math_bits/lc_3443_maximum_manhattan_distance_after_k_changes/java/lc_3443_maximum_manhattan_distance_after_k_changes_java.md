<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3443 — Maximum Manhattan Distance After K Changes

### *Bit Manipulation & Math · Hash Table, Math, String, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3443** | 🟡 Medium | Hash Table, Math, String, Counting | [`Solution3443_MaximumManhattanDistanceAfterKChanges_Approach1.java`](./Solution3443_MaximumManhattanDistanceAfterKChanges_Approach1.java) · [`Solution3443_MaximumManhattanDistanceAfterKChanges_Approach2.java`](./Solution3443_MaximumManhattanDistanceAfterKChanges_Approach2.java) · [`Solution3443_MaximumManhattanDistanceAfterKChanges_Approach3.java`](./Solution3443_MaximumManhattanDistanceAfterKChanges_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-manhattan-distance-after-k-changes/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a string `s` consisting of the characters `'N'`, `'S'`, `'E'`, and `'W'`, where `s[i]` indicates movements in an infinite grid:

  * `'N'` : Move north by 1 unit.
  * `'S'` : Move south by 1 unit.
  * `'E'` : Move east by 1 unit.
  * `'W'` : Move west by 1 unit.



Initially, you are at the origin `(0, 0)`. You can change **at most** `k` characters to any of the four directions.

Find the **maximum** **Manhattan distance** from the origin that can be achieved **at any time** while performing the movements **in order**.

The **Manhattan Distance** between two cells `(x_i, y_i)` and `(x_j, y_j)` is `|x_i - x_j| + |y_i - y_j|`. 

**Example 1:**

**Input:** s = "NWSE", k = 1

**Output:** 3

**Explanation:**

Change `s[2]` from `'S'` to `'N'`. The string `s` becomes `"NWNE"`.

Movement | Position (x, y) | Manhattan Distance | Maximum  
---|---|---|---  
s[0] == 'N' | (0, 1) | 0 + 1 = 1 | 1  
s[1] == 'W' | (-1, 1) | 1 + 1 = 2 | 2  
s[2] == 'N' | (-1, 2) | 1 + 2 = 3 | 3  
s[3] == 'E' | (0, 2) | 0 + 2 = 2 | 3  
  
The maximum Manhattan distance from the origin that can be achieved is 3. Hence, 3 is the output.

**Example 2:**

**Input:** s = "NSWWEW", k = 3

**Output:** 6

**Explanation:**

Change `s[1]` from `'S'` to `'N'`, and `s[4]` from `'E'` to `'W'`. The string `s` becomes `"NNWWWW"`.

The maximum Manhattan distance from the origin that can be achieved is 6. Hence, 6 is the output.

**Constraints:**

  * `1 <= s.length <= 10^5`
  * `0 <= k <= s.length`
  * `s` consists of only `'N'`, `'S'`, `'E'`, and `'W'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3443_MaximumManhattanDistanceAfterKChanges_Approach1.java`](./Solution3443_MaximumManhattanDistanceAfterKChanges_Approach1.java)

```java
import java.util.*;

public class Solution3443_MaximumManhattanDistanceAfterKChanges_Approach1 {

    public int maxDistance(String s, int k) {
        int ans = 0;
        int north = 0, south = 0, east = 0, west = 0;
        for (char it : s.toCharArray()) {
            switch (it) {
                case 'N':
                    north++;
                    break;
                case 'S':
                    south++;
                    break;
                case 'E':
                    east++;
                    break;
                case 'W':
                    west++;
                    break;
            }
            int times1 = Math.min(Math.min(north, south), k); // modification times for N and S
            int times2 = Math.min(Math.min(east, west), k - times1); // modification times for E and W
            ans = Math.max(
                ans,
                count(north, south, times1) + count(east, west, times2)
            );
        }
        return ans;
    }

    private int count(int drt1, int drt2, int times) {
        return Math.abs(drt1 - drt2) + times * 2; // Calculate modified Manhattan distance
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3443_MaximumManhattanDistanceAfterKChanges_Approach2.java`](./Solution3443_MaximumManhattanDistanceAfterKChanges_Approach2.java)

```java
import java.util.*;

public class Solution3443_MaximumManhattanDistanceAfterKChanges_Approach2 {

    public int maxDistance(String s, int k) {
        int latitude = 0, longitude = 0, ans = 0;
        int n = s.length();
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            switch (c) {
                case 'N':
                    latitude++;
                    break;
                case 'S':
                    latitude--;
                    break;
                case 'E':
                    longitude++;
                    break;
                case 'W':
                    longitude--;
                    break;
            }
            ans = Math.max(
                ans,
                Math.min(
                    Math.abs(latitude) + Math.abs(longitude) + k * 2,
                    i + 1
                )
            );
        }
        return ans;
    }
}
```

### 💡 Approach 3: Interview Approaches O(4*n) to (not like editorial) O(n) || Easy Explained with illustration/dry run — [`Solution3443_MaximumManhattanDistanceAfterKChanges_Approach3.java`](./Solution3443_MaximumManhattanDistanceAfterKChanges_Approach3.java)

#### 📝 Explanation

**Video Explanation**

Note : this is a good math based question, if you have think of using recursion to get best possible change in direction to get max distance then you will going to have a TLE

**Lecture Notes & Thinking Analogy**

> This notes are hand prepared, They are long but ensures you grasp the concept and approach to solve this problem
This Might have illustration, dry run, concept approaches, etc...

**Question Explaining**
<details>
<summary>Click to View</summary>

</details>

>

**Example** : Difference in distance when Traversing without k and with k
<details>
<summary>Click to View</summary>

</details>

>

**Imp. Observation** : What is `at-most k` really trying to say ?
<details>
<summary>Click to View</summary>

And for that enemy direction, k will be used to counter it.

</details>

>

**Observation-01** : Good Direction [ Conclusion from above ]
<details>
<summary>Click to View</summary>

</details>

>

**Dry Run for every Good direction**
<details>
<summary>Click to View</summary>

</details>

>

**Observation-02 (single pass)** : Let's try to calculate for all 4 good direction together
<details>
<summary>Click to View</summary>

</details>

>

**Dry Run to get a better idea**
<details>
<summary>Click to View</summary>

</details>

>

_Explanation source: [original post](https://leetcode.com/problems/maximum-manhattan-distance-after-k-changes/solutions/6863779/)_

```java
import java.util.*;

public class Solution3443_MaximumManhattanDistanceAfterKChanges_Approach3 {
    // a, b are main direction else direction enemy
    private int solve(char a, char b, String s, int k) {
        int dist = 0, mx = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == a || ch == b) {
                dist++;
            } else {
                if (k > 0) {
                    k--;
                    dist++;
                } else {
                    mx = Math.max(mx, dist);
                    dist--;
                }
            }
        }

        mx = Math.max(mx, dist);
        return mx;
    }

    public int maxDistance(String s, int k) {
        if (k == s.length()) return k;

        // good direction
        int nw = solve('N', 'W', s, k);
        int ne = solve('N', 'E', s, k);
        int sw = solve('S', 'W', s, k);
        int se = solve('S', 'E', s, k);

        return Math.max(Math.max(nw, ne), Math.max(sw, se));
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3443_MaximumManhattanDistanceAfterKChanges_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3443_maximum_manhattan_distance_after_k_changes/java/Solution3443_MaximumManhattanDistanceAfterKChanges_Approach1Test.java)
- [`Solution3443_MaximumManhattanDistanceAfterKChanges_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3443_maximum_manhattan_distance_after_k_changes/java/Solution3443_MaximumManhattanDistanceAfterKChanges_Approach2Test.java)
- [`Solution3443_MaximumManhattanDistanceAfterKChanges_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3443_maximum_manhattan_distance_after_k_changes/java/Solution3443_MaximumManhattanDistanceAfterKChanges_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
