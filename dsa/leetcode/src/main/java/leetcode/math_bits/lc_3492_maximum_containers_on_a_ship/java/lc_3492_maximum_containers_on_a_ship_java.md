<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3492 — Maximum Containers on a Ship

### *Bit Manipulation & Math · Math*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3492** | 🟢 Easy | Math | [`Solution3492_MaximumContainersOnAShip_Approach1.java`](./Solution3492_MaximumContainersOnAShip_Approach1.java) · [`Solution3492_MaximumContainersOnAShip_Approach2.java`](./Solution3492_MaximumContainersOnAShip_Approach2.java) · [`Solution3492_MaximumContainersOnAShip_Approach3.java`](./Solution3492_MaximumContainersOnAShip_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-containers-on-a-ship/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a positive integer `n` representing an `n x n` cargo deck on a ship. Each cell on the deck can hold one container with a weight of **exactly** `w`.

However, the total weight of all containers, if loaded onto the deck, must not exceed the ship's maximum weight capacity, `maxWeight`.

Return the **maximum** number of containers that can be loaded onto the ship.

**Example 1:**

**Input:** n = 2, w = 3, maxWeight = 15

**Output:** 4

**Explanation:**

The deck has 4 cells, and each container weighs 3. The total weight of loading all containers is 12, which does not exceed `maxWeight`.

**Example 2:**

**Input:** n = 3, w = 5, maxWeight = 20

**Output:** 4

**Explanation:**

The deck has 9 cells, and each container weighs 5. The maximum number of containers that can be loaded without exceeding `maxWeight` is 4.

**Constraints:**

  * `1 <= n <= 1000`
  * `1 <= w <= 1000`
  * `1 <= maxWeight <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: ⌚ONE-LINER⌚| O(1)🚀 || [C++/Java/Py3/JS]⚡EASY SOLUTION w EXPLANATION🍨 — [`Solution3492_MaximumContainersOnAShip_Approach1.java`](./Solution3492_MaximumContainersOnAShip_Approach1.java)

#### 📝 Explanation

**Intuition**

The problem requires us to determine the maximum number of containers that can be placed on an `n x n` cargo deck while ensuring the total weight does not exceed `maxWeight`.

- The deck can hold at most `n * n` containers.
- Each container has a weight of `w`, so the total weight of all `k` containers is `k * w`.
- The ship's weight limit `maxWeight` restricts how many containers can be placed.

Thus, we take the minimum of `n * n` (the deck's maximum capacity) and `maxWeight / w` (the weight-constrained maximum).

---

**Approach**

1. Compute the total number of containers that the `n x n` deck can hold:
  ` max_possible = n × n`
2. Compute the maximum number of containers that the ship can support under the weight constraint:
   `max_by_weight = ⌊maxWeight / w⌋`
3. Return the minimum of these two values:
   `result = min(max_possible, max_by_weight)`
---

**Complexity**

- **Time Complexity:** `O(1)`
- **Space Complexity:** `O(1)`
---

_Explanation source: [original post](https://leetcode.com/problems/maximum-containers-on-a-ship/solutions/6568930/)_

```java
import java.util.*;

public class Solution3492_MaximumContainersOnAShip_Approach1 {
    public int maxContainers(int n, int w, int maxWeight) {
        return (n*n > maxWeight/w) ? maxWeight / w : n*n;
    }
}
```

### 💡 Approach 2: Easy & Detailed Solution✅ |TC: O(1) 🔥 | Step - By - Step Explain 🚀 | C++ | Java | Py | Js   — [`Solution3492_MaximumContainersOnAShip_Approach2.java`](./Solution3492_MaximumContainersOnAShip_Approach2.java)

#### 📝 Explanation

**🧠 Intuition**

The problem requires us to determine the maximum number of containers that can be placed on an `n x n` desk while ensuring that their total weight does not exceed `maxWeight`.

- The **total number of containers** that can fit on the desk is `n * n`.
- Each container has a weight of `w`.
- The goal is to find the maximum number of containers such that their total weight stays within `maxWeight`.

---

**🚀 Approach**

1. **Calculate the total possible containers**:
   - Since the desk is a square of size `n x n`, it can hold `desk = n * n` containers.

2. **Check weight constraints**:
   - If all `desk` containers can fit within the given weight limit (`desk * w <= maxWeight`), return `desk`.
   - Otherwise, decrement the number of containers one by one until the condition holds.

3. **Optimized Calculation**:
   - Instead of iterating, we can directly compute the answer as:

   - This gives us the maximum valid number of containers in **constant time** instead of using a loop.

---

**⏳ Complexity Analysis**

- **Time Complexity**:
  - *Brute Force*: \(O(n^2)\) (if we check each possible count)
  - **Optimized Approach**: \(O(1)\) ✅ (since we use direct computation)

- **Space Complexity**:
  - \(O(1)\) ✅ (Only a few integer variables are used)

---

**📌 Step-by-Step Execution**

Example: `n = 3, w = 4, maxWeight = 20`

| Step | Desk | desk * w | Condition (≤ maxWeight) | Action |
|------|------|----------|------------------------|--------|
| 1    | 9    | 36       | No ❌                  | Reduce desk → 8 |
| 2    | 8    | 32       | No ❌                  | Reduce desk → 7 |
| 3    | 7    | 28       | No ❌                  | Reduce desk → 6 |
| 4    | 6    | 24       | No ❌                  | Reduce desk → 5 |
| 5    | 5    | 20       | Yes ✅                 | Store ans = 5, exit loop |

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/maximum-containers-on-a-ship/solutions/6568603/)_

```java
import java.util.*;

public class Solution3492_MaximumContainersOnAShip_Approach2 {
    public int maxContainers(int n, int w, int maxWeight) {
        // Calculate the total number of containers that can be placed on the desk
        int desk = n * n;  
        int ans = 0; // Variable to store the maximum number of containers that can be supported

        // Iterate from the maximum possible number of containers down to 0
        for (int i = desk; i >= 0; i--) {
            // Check if the total weight of 'desk' containers is within the maximum weight limit
            if (desk * w <= maxWeight) {
                ans = desk; // If valid, store the answer
                break; // Exit the loop as we've found the maximum possible containers
            } else {
                desk--; // If weight exceeds maxWeight, reduce the number of containers and check again
            }
        }
        
        return ans; // Return the maximum number of containers that can be supported
    }
}
```

### 💡 Approach 3: [Python, Java, C++] Elegant & Short | Math — [`Solution3492_MaximumContainersOnAShip_Approach3.java`](./Solution3492_MaximumContainersOnAShip_Approach3.java)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(1)$$
- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/maximum-containers-on-a-ship/solutions/6573063/)_

```java
import java.util.*;

public class Solution3492_MaximumContainersOnAShip_Approach3 {
    public int maxContainers(int n, int w, int maxWeight) {
        return Math.min(n * n, maxWeight / w);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3492_MaximumContainersOnAShip_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3492_maximum_containers_on_a_ship/java/Solution3492_MaximumContainersOnAShip_Approach1Test.java)
- [`Solution3492_MaximumContainersOnAShip_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3492_maximum_containers_on_a_ship/java/Solution3492_MaximumContainersOnAShip_Approach2Test.java)
- [`Solution3492_MaximumContainersOnAShip_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3492_maximum_containers_on_a_ship/java/Solution3492_MaximumContainersOnAShip_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
