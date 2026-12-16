<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #849 — Maximize Distance to Closest Person

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#849** | 🟡 Medium | Array | [`Solution0849_MaximizeDistanceToClosestPerson_Approach1.java`](./Solution0849_MaximizeDistanceToClosestPerson_Approach1.java) · [`Solution0849_MaximizeDistanceToClosestPerson_Approach2.java`](./Solution0849_MaximizeDistanceToClosestPerson_Approach2.java) · [`Solution0849_MaximizeDistanceToClosestPerson_Approach3.java`](./Solution0849_MaximizeDistanceToClosestPerson_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximize-distance-to-closest-person/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array representing a row of `seats` where `seats[i] = 1` represents a person sitting in the `i^th` seat, and `seats[i] = 0` represents that the `i^th` seat is empty **(0-indexed)**.

There is at least one empty seat, and at least one person sitting.

Alex wants to sit in the seat such that the distance between him and the closest person to him is maximized. 

Return _that maximum distance to the closest person_.

**Example 1:**

![](./images/lc_0849_maximize_distance_to_closest_person_img1.jpg)
    
    
    **Input:** seats = [1,0,0,0,1,0,1]
    **Output:** 2
    **Explanation:**
    If Alex sits in the second open seat (i.e. seats[2]), then the closest person has distance 2.
    If Alex sits in any other open seat, the closest person has distance 1.
    Thus, the maximum distance to the closest person is 2.
    

**Example 2:**
    
    
    **Input:** seats = [1,0,0,0]
    **Output:** 3
    **Explanation:**
    If Alex sits in the last seat (i.e. seats[3]), the closest person is 3 seats away.
    This is the maximum distance possible, so the answer is 3.
    

**Example 3:**
    
    
    **Input:** seats = [0,1]
    **Output:** 1
    

**Constraints:**

  * `2 <= seats.length <= 2 * 10^4`
  * `seats[i]` is `0` or `1`.
  * At least one seat is **empty**.
  * At least one seat is **occupied**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0849_MaximizeDistanceToClosestPerson_Approach1.java`](./Solution0849_MaximizeDistanceToClosestPerson_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

* All your need is to count the `pre_zeros`, `suf_zeros`, `max_zeros`
* `return max(pre_zeros, suf_zeros, (max_zeros + 1) // 2)`
* all done

**C++**

**Python**

**Java**

_Explanation source: [original post](https://leetcode.com/problems/maximize-distance-to-closest-person/solutions/1693404/)_

```java
import java.util.*;

public class Solution0849_MaximizeDistanceToClosestPerson_Approach1 {
    public int maxDistToClosest(int[] seats) {
        int N = seats.length;
        int[] left = new int[N], right = new int[N];
        Arrays.fill(left, N);
        Arrays.fill(right, N);

        for (int i = 0; i < N; ++i) {
            if (seats[i] == 1) left[i] = 0;
            else if (i > 0) left[i] = left[i-1] + 1;
        }

        for (int i = N-1; i >= 0; --i) {
            if (seats[i] == 1) right[i] = 0;
            else if (i < N-1) right[i] = right[i+1] + 1;
        }

        int ans = 0;
        for (int i = 0; i < N; ++i)
            if (seats[i] == 0)
                ans = Math.max(ans, Math.min(left[i], right[i]));
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0849_MaximizeDistanceToClosestPerson_Approach2.java`](./Solution0849_MaximizeDistanceToClosestPerson_Approach2.java)

```java
import java.util.*;

public class Solution0849_MaximizeDistanceToClosestPerson_Approach2 {
    public int maxDistToClosest(int[] seats) {
        int N = seats.length;
        int prev = -1, future = 0;
        int ans = 0;

        for (int i = 0; i < N; ++i) {
            if (seats[i] == 1) {
                prev = i;
            } else {
                while (future < N && seats[future] == 0 || future < i)
                    future++;

                int left = prev == -1 ? N : i - prev;
                int right = future == N ? N : future - i;
                ans = Math.max(ans, Math.min(left, right));
            }
        }

        return ans;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0849_MaximizeDistanceToClosestPerson_Approach3.java`](./Solution0849_MaximizeDistanceToClosestPerson_Approach3.java)

```java
import java.util.*;

public class Solution0849_MaximizeDistanceToClosestPerson_Approach3 {
    public int maxDistToClosest(int[] seats) {
        int N = seats.length;
        int K = 0; //current longest group of empty seats
        int ans = 0;

        for (int i = 0; i < N; ++i) {
            if (seats[i] == 1) {
                K = 0;
            } else {
                K++;
                ans = Math.max(ans, (K + 1) / 2);
            }
        }

        for (int i = 0; i < N; ++i)  if (seats[i] == 1) {
            ans = Math.max(ans, i);
            break;
        }

        for (int i = N-1; i >= 0; --i)  if (seats[i] == 1) {
            ans = Math.max(ans, N - 1 - i);
            break;
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0849_MaximizeDistanceToClosestPerson_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0849_maximize_distance_to_closest_person/java/Solution0849_MaximizeDistanceToClosestPerson_Approach1Test.java)
- [`Solution0849_MaximizeDistanceToClosestPerson_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0849_maximize_distance_to_closest_person/java/Solution0849_MaximizeDistanceToClosestPerson_Approach2Test.java)
- [`Solution0849_MaximizeDistanceToClosestPerson_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_0849_maximize_distance_to_closest_person/java/Solution0849_MaximizeDistanceToClosestPerson_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
