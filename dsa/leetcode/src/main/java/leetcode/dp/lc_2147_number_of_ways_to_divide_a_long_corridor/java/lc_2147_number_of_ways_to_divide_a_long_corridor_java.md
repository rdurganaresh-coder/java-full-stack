<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2147 — Number of Ways to Divide a Long Corridor

### *Dynamic Programming · Math, String, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2147** | 🔴 Hard | Math, String, Dynamic Programming | [`Solution2147_NumberOfWaysToDivideALongCorridor_Approach1.java`](./Solution2147_NumberOfWaysToDivideALongCorridor_Approach1.java) · [`Solution2147_NumberOfWaysToDivideALongCorridor_Approach2.java`](./Solution2147_NumberOfWaysToDivideALongCorridor_Approach2.java) · [`Solution2147_NumberOfWaysToDivideALongCorridor_Approach3.java`](./Solution2147_NumberOfWaysToDivideALongCorridor_Approach3.java) | [Open Problem](https://leetcode.com/problems/number-of-ways-to-divide-a-long-corridor/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Along a long library corridor, there is a line of seats and decorative plants. You are given a **0-indexed** string `corridor` of length `n` consisting of letters `'S'` and `'P'` where each `'S'` represents a seat and each `'P'` represents a plant.

One room divider has **already** been installed to the left of index `0`, and **another** to the right of index `n - 1`. Additional room dividers can be installed. For each position between indices `i - 1` and `i` (`1 <= i <= n - 1`), at most one divider can be installed.

Divide the corridor into non-overlapping sections, where each section has **exactly two seats** with any number of plants. There may be multiple ways to perform the division. Two ways are **different** if there is a position with a room divider installed in the first way but not in the second way.

Return _the number of ways to divide the corridor_. Since the answer may be very large, return it **modulo** `10^9 + 7`. If there is no way, return `0`.

**Example 1:**

![](./images/lc_2147_number_of_ways_to_divide_a_long_corridor_img1.png)
    
    
    **Input:** corridor = "SSPPSPS"
    **Output:** 3
    **Explanation:** There are 3 different ways to divide the corridor.
    The black bars in the above image indicate the two room dividers already installed.
    Note that in each of the ways, **each** section has exactly **two** seats.
    

**Example 2:**

![](./images/lc_2147_number_of_ways_to_divide_a_long_corridor_img2.png)
    
    
    **Input:** corridor = "PPSPSP"
    **Output:** 1
    **Explanation:** There is only 1 way to divide the corridor, by not installing any additional dividers.
    Installing any would create some section that does not have exactly two seats.
    

**Example 3:**

![](./images/lc_2147_number_of_ways_to_divide_a_long_corridor_img3.png)
    
    
    **Input:** corridor = "S"
    **Output:** 0
    **Explanation:** There is no way to divide the corridor because there will always be a section that does not have exactly two seats.
    

**Constraints:**

  * `n == corridor.length`
  * `1 <= n <= 10^5`
  * `corridor[i]` is either `'S'` or `'P'`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2147_NumberOfWaysToDivideALongCorridor_Approach1.java`](./Solution2147_NumberOfWaysToDivideALongCorridor_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**🔥 Observations**

* As we know that each subarray must have exactly 2 `S` (seats) and the number of plants can be anything.
* Since each subarray must have **exactly 2 seats**, the total number of seats **must be a multiple of 2**, if not then an arrangement is not possible and we can simply `return 0`.

* For cases like the one above, we must realise that the plants at the start and at the end, have only one option to form a valid subarray.
    * Plant at `1` can only join the subarray formed by seats `[2, 3]`
    * Plant at `8` can only join the subarray formed by seats `[6, 7]`.
* So we only need to worry about the plants placed in the region : [The right of 2 leftmost seats, The left of 2 seats rightmost seats]. Which in this case looks like the region in red in the image below.

---
**❓ Number of ways to place the bars?**

- For every `K` plants placed, there are `K + 1` ways to add a bar, as there are 3 options :
1. The plants joins the right subarray :

2. The plants join the left subarray :

3. Each plant joins one subarray to the left & right :

- For the case of 4 plants in the middle, there would be 5 rods, as shown in the image below,

- So its trivial to observe here that only the **number of dividers in the middle keep increasing by 1 for each plant we add**.
- Therefore, the `number of dividers = number of plants + 1`
- For example,
    - If there is 1 plant, there are 2 possible divider positions.
    - If there are 2 plants, there are 3 possible divider positions, and so on.
- Since the choice of divider position in each such gap is **independent of the others**, the total number of ways is the **product of the number of divider positions for all gaps**.
* Question.) Why do we take their product?
    - This is basically the equivalent to a simple combinatorics problem, What are the number of ways to give 5 distinct gifts to 3 children?
    - As each child as 5 ways to receive a gift, the number of ways are `5 * 5 * 5` = 125 ways.
- So for the case below,

- We can simply take the product of ways to place dividers of each gap to get our final result.
- The last trivial observation is that : The distance between the first seats of **two consecutive seat pairs** = **Number of dividers** between them.
- Therefore, for each **consecutive pair group of seats**, we only need to consider the distance between the **first seat** of the current pair and the first seat of the next pair and return the product of all such pair-wise differences.
---
**💻 Implementation**

---
- As for every `pos[i]`, we're only concerned with `pos[i - 1]`, therefore we can also solve this problem in $$O(1)$$ space as well.
**⭐ Optimal O(1) Space**

---

_Explanation source: [original post](https://leetcode.com/problems/number-of-ways-to-divide-a-long-corridor/solutions/7412007/)_

```java
import java.util.*;

public class Solution2147_NumberOfWaysToDivideALongCorridor_Approach1 {
    // Store 1000000007 in a variable for convenience
    private static final int MOD = 1_000_000_007;

    // Count the number of ways to divide from "index" to the last index
    // with "seats" number of "S" in the current section
    private int count(int index, int seats, String corridor, Map<Pair<Integer, Integer>, Integer> cache) {
        // If we have reached the end of the corridor, then
        // the current section is valid only if "seats" is 2
        if (index == corridor.length()) {
            return seats == 2 ? 1 : 0;
        }

        // If we have already computed the result of this sub-problem,
        // then return the cached result
        if (cache.containsKey(new Pair<>(index, seats))) {
            return cache.get(new Pair<>(index, seats));
        }

        // Result of the sub-problem
        int result = 0;

        // If the current section has exactly 2 "S"
        if (seats == 2) {
            // If the current element is "S", then we have to close the
            // section and start a new section from this index. Next index
            // will have one "S" in the current section
            if (corridor.charAt(index) == 'S') {
                result = count(index + 1, 1, corridor, cache);
            } else {
                // If the current element is "P", then we have two options
                // 1. Close the section and start a new section from this index
                // 2. Keep growing the section
                result = (count(index + 1, 0, corridor, cache) + count(index + 1, 2, corridor, cache)) % MOD;  
            }
        } else {
            // Keep growing the section. Increment "seats" if present
            // element is "S"
            if (corridor.charAt(index) == 'S') {
                result = count(index + 1, seats + 1, corridor, cache);
            } else {
                result = count(index + 1, seats, corridor, cache);
            }
        }

        // Memoize the result, and return it
        cache.put(new Pair<>(index, seats), result);
        return result;
    }


    public int numberOfWays(String corridor) {
        // Cache the result of each sub-problem
        Map<Pair<Integer, Integer>, Integer> cache = new HashMap<>();

        // Call the count function
        return count(0, 0, corridor, cache);
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2147_NumberOfWaysToDivideALongCorridor_Approach2.java`](./Solution2147_NumberOfWaysToDivideALongCorridor_Approach2.java)

```java
import java.util.*;

public class Solution2147_NumberOfWaysToDivideALongCorridor_Approach2 {
    public int numberOfWays(String corridor) {
        // Store 1000000007 in a variable for convenience
        final int MOD = 1_000_000_007;

        // Initialize the array to store the result of each sub-problem
        int[][] count = new int[corridor.length() + 1][3];

        // Base cases
        count[corridor.length()][0] = 0;
        count[corridor.length()][1] = 0;
        count[corridor.length()][2] = 1;

        // Fill the array in a bottom-up fashion
        for (int index = corridor.length() - 1; index >= 0; index--) {
            if (corridor.charAt(index) == 'S') {
                count[index][0] = count[index + 1][1];
                count[index][1] = count[index + 1][2];
                count[index][2] = count[index + 1][1];
            } else {
                count[index][0] = count[index + 1][0];
                count[index][1] = count[index + 1][1];
                count[index][2] = (count[index + 1][0] + count[index + 1][2]) % MOD;
            }
        }

        // Return the result
        return count[0][0];
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2147_NumberOfWaysToDivideALongCorridor_Approach3.java`](./Solution2147_NumberOfWaysToDivideALongCorridor_Approach3.java)

```java
import java.util.*;

public class Solution2147_NumberOfWaysToDivideALongCorridor_Approach3 {
    public int numberOfWays(String corridor) {
        // Store 1000000007 in a variable for convenience
        final int MOD = 1_000_000_007;

        // Initial values of three variables
        int zero = 0;
        int one = 0;
        int two = 1;

        // Compute using derived equations
        for (char thing : corridor.toCharArray()) {
            if (thing == 'S') {
                zero = one;
                int temp = one;
                one = two;
                two = temp;
            } else {
                two = (two + zero) % MOD;
            }
        }

        // Return the result
        return zero;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2147_NumberOfWaysToDivideALongCorridor_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2147_number_of_ways_to_divide_a_long_corridor/java/Solution2147_NumberOfWaysToDivideALongCorridor_Approach1Test.java)
- [`Solution2147_NumberOfWaysToDivideALongCorridor_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2147_number_of_ways_to_divide_a_long_corridor/java/Solution2147_NumberOfWaysToDivideALongCorridor_Approach2Test.java)
- [`Solution2147_NumberOfWaysToDivideALongCorridor_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2147_number_of_ways_to_divide_a_long_corridor/java/Solution2147_NumberOfWaysToDivideALongCorridor_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
