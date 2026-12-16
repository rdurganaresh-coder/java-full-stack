<a id="top"></a>

[← Back to Strings](../../README.md)

<div align="center">

# 🧩 #2391 — Minimum Amount of Time to Collect Garbage

### *Strings · Array, String, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2391** | 🟡 Medium | Array, String, Prefix Sum | [`Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach1.java`](./Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach1.java) · [`Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach2.java`](./Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach2.java) · [`Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach3.java`](./Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-amount-of-time-to-collect-garbage/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** array of strings `garbage` where `garbage[i]` represents the assortment of garbage at the `i^th` house. `garbage[i]` consists only of the characters `'M'`, `'P'` and `'G'` representing one unit of metal, paper and glass garbage respectively. Picking up **one** unit of any type of garbage takes `1` minute.

You are also given a **0-indexed** integer array `travel` where `travel[i]` is the number of minutes needed to go from house `i` to house `i + 1`.

There are three garbage trucks in the city, each responsible for picking up one type of garbage. Each garbage truck starts at house `0` and must visit each house **in order** ; however, they do **not** need to visit every house.

Only **one** garbage truck may be used at any given moment. While one truck is driving or picking up garbage, the other two trucks **cannot** do anything.

Return _the**minimum** number of minutes needed to pick up all the garbage._

**Example 1:**
    
    
    **Input:** garbage = ["G","P","GP","GG"], travel = [2,4,3]
    **Output:** 21
    **Explanation:**
    The paper garbage truck:
    1. Travels from house 0 to house 1
    2. Collects the paper garbage at house 1
    3. Travels from house 1 to house 2
    4. Collects the paper garbage at house 2
    Altogether, it takes 8 minutes to pick up all the paper garbage.
    The glass garbage truck:
    1. Collects the glass garbage at house 0
    2. Travels from house 0 to house 1
    3. Travels from house 1 to house 2
    4. Collects the glass garbage at house 2
    5. Travels from house 2 to house 3
    6. Collects the glass garbage at house 3
    Altogether, it takes 13 minutes to pick up all the glass garbage.
    Since there is no metal garbage, we do not need to consider the metal garbage truck.
    Therefore, it takes a total of 8 + 13 = 21 minutes to collect all the garbage.
    

**Example 2:**
    
    
    **Input:** garbage = ["MMM","PGM","GP"], travel = [3,10]
    **Output:** 37
    **Explanation:**
    The metal garbage truck takes 7 minutes to pick up all the metal garbage.
    The paper garbage truck takes 15 minutes to pick up all the paper garbage.
    The glass garbage truck takes 15 minutes to pick up all the glass garbage.
    It takes a total of 7 + 15 + 15 = 37 minutes to collect all the garbage.
    

**Constraints:**

  * `2 <= garbage.length <= 10^5`
  * `garbage[i]` consists of only the letters `'M'`, `'P'`, and `'G'`.
  * `1 <= garbage[i].length <= 10`
  * `travel.length == garbage.length - 1`
  * `1 <= travel[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach1.java`](./Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Observation 1:
"While one truck is driving or picking up garbage, the other two trucks cannot do anything."
We can simply sum up the total running time for each truck,
they don\'t affect each other.

Observation 2:
"Picking up one unit of any type of garbage takes 1 minute."
We don\'t care how many units for each type,
we only care the total amount.

Observation 3:
"however, they do not need to visit every house."
We only care the position of the last garbage for each type
<br>

**Explanation**

1. Firstly sum up the amount of gabages in total.
2. Second find up the last position for each type.
3. Calculate the prefix sum array of the travel distance.
3. Sum up the distance for each type of garbage.
<br>

**Complexity**

Time `O(garbage + travel)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/minimum-amount-of-time-to-collect-garbage/solutions/2492774/)_

```java
import java.util.*;

public class Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach1 {

    public int garbageCollection(String[] garbage, int[] travel) {
        // Array to store the prefix sum in travel.
        int[] prefixSum = new int[travel.length + 1];
        prefixSum[1] = travel[0];
        for (int i = 1; i < travel.length; i++) {
            prefixSum[i + 1] = prefixSum[i] + travel[i];
        }

        // Map to store garbage type to the last house index.
        Map<Character, Integer> garbageLastPos = new HashMap<
            Character,
            Integer
        >();

        // Map to store the total count of each type of garbage in all houses.
        Map<Character, Integer> garbageCount = new HashMap<
            Character,
            Integer
        >();
        for (int i = 0; i < garbage.length; i++) {
            for (char c : garbage[i].toCharArray()) {
                garbageLastPos.put(c, i);
                garbageCount.put(c, garbageCount.getOrDefault(c, 0) + 1);
            }
        }

        String garbageTypes = "MPG";
        int ans = 0;
        for (char c : garbageTypes.toCharArray()) {
            // Add only if there is at least one unit of this garbage.
            if (garbageCount.containsKey(c)) {
                ans += prefixSum[garbageLastPos.get(c)] + garbageCount.get(c);
            }
        }

        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach2.java`](./Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach2.java)

```java
import java.util.*;

public class Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach2 {

    public int garbageCollection(String[] garbage, int[] travel) {
        // Store the prefix sum in travel itself.
        for (int i = 1; i < travel.length; i++) {
            travel[i] = travel[i - 1] + travel[i];
        }

        // Map to store garbage type to the last house index.
        Map<Character, Integer> garbageLastPos = new HashMap<
            Character,
            Integer
        >();
        int ans = 0;
        for (int i = 0; i < garbage.length; i++) {
            for (char c : garbage[i].toCharArray()) {
                garbageLastPos.put(c, i);
            }
            ans += garbage[i].length();
        }

        String garbageTypes = "MPG";
        for (char c : garbageTypes.toCharArray()) {
            // No travel time is required if the last house is at index 0.
            ans +=
            (garbageLastPos.getOrDefault(c, 0) == 0
                    ? 0
                    : travel[garbageLastPos.get(c) - 1]);
        }

        return ans;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach3.java`](./Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach3.java)

```java
import java.util.*;

public class Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach3 {

    public int garbageCollection(String[] garbage, int[] travel) {
        Boolean M = false, P = false, G = false;
        int ans = garbage[0].length();

        for (int i = garbage.length - 1; i > 0; i--) {
            M |= garbage[i].contains("M");
            P |= garbage[i].contains("P");
            G |= garbage[i].contains("G");
            ans +=
            travel[i - 1] * ((M ? 1 : 0) + (P ? 1 : 0) + (G ? 1 : 0)) +
            garbage[i].length();
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach1Test.java`](../../../../../../test/java/leetcode/strings/lc_2391_minimum_amount_of_time_to_collect_garbage/java/Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach1Test.java)
- [`Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach2Test.java`](../../../../../../test/java/leetcode/strings/lc_2391_minimum_amount_of_time_to_collect_garbage/java/Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach2Test.java)
- [`Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach3Test.java`](../../../../../../test/java/leetcode/strings/lc_2391_minimum_amount_of_time_to_collect_garbage/java/Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
