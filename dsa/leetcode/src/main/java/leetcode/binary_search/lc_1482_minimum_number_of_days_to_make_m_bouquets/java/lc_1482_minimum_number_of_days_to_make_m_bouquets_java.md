<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1482 — Minimum Number of Days to Make m Bouquets

### *Binary Search · Array, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1482** | 🟡 Medium | Array, Binary Search | [`Solution1482_MinimumNumberOfDaysToMakeMBouquets.java`](./Solution1482_MinimumNumberOfDaysToMakeMBouquets.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-days-to-make-m-bouquets/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `bloomDay`, an integer `m` and an integer `k`.

You want to make `m` bouquets. To make a bouquet, you need to use `k` **adjacent flowers** from the garden.

The garden consists of `n` flowers, the `i^th` flower will bloom in the `bloomDay[i]` and then can be used in **exactly one** bouquet.

Return the **minimum** number of days you need to wait to be able to make m bouquets from the garden. If it is impossible to make m bouquets return -1.

**Example 1:**
    
    
    **Input:** bloomDay = [1,10,3,10,2], m = 3, k = 1
    **Output:** 3
    **Explanation:** Let us see what happened in the first three days. x means flower bloomed and _ means flower did not bloom in the garden.
    We need 3 bouquets each should contain 1 flower.
    After day 1: [x, _, _, _, _]   // we can only make one bouquet.
    After day 2: [x, _, _, _, x]   // we can only make two bouquets.
    After day 3: [x, _, x, _, x]   // we can make 3 bouquets. The answer is 3.
    

**Example 2:**
    
    
    **Input:** bloomDay = [1,10,3,10,2], m = 3, k = 2
    **Output:** -1
    **Explanation:** We need 3 bouquets each has 2 flowers, that means we need 6 flowers. We only have 5 flowers so it is impossible to get the needed bouquets and we return -1.
    

**Example 3:**
    
    
    **Input:** bloomDay = [7,7,7,7,12,7,7], m = 2, k = 3
    **Output:** 12
    **Explanation:** We need 2 bouquets each should have 3 flowers.
    Here is the garden after the 7 and 12 days:
    After day 7: [x, x, x, x, _, x, x]
    We can make one bouquet of the first three flowers that bloomed. We cannot make another bouquet from the last three flowers that bloomed because they are not adjacent.
    After day 12: [x, x, x, x, x, x, x]
    It is obvious that we can make two bouquets in different ways.
    

**Constraints:**

  * `bloomDay.length == n`
  * `1 <= n <= 10^5`
  * `1 <= bloomDay[i] <= 10^9`
  * `1 <= m <= 10^6`
  * `1 <= k <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1482_MinimumNumberOfDaysToMakeMBouquets.java`](./Solution1482_MinimumNumberOfDaysToMakeMBouquets.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

<!-- **If you want a video for this question please write in the comments** -->

Follow me on Instagram : https://www.instagram.com/divyansh.nishad/

---

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem revolves around finding the minimum number of days required to make `m` bouquets, where each bouquet requires `k` adjacent flowers that have bloomed. Given the constraints, a direct approach might not be feasible due to the potential size of the input. Instead, a binary search approach combined with a helper function to validate bouquet formation within a given number of days can be efficient.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Initial Check**:
   - If `m * k` exceeds the length of the `bloomDay` array, it\'s impossible to make `m` bouquets, so return `-1`.

2. **Binary Search Setup**:
   - Use binary search to determine the minimum number of days required.
   - Initialize `low` to 1 (the minimum possible day) and `high` to \\(10^9\\) (the maximum possible day given the constraints).

3. **Binary Search Execution**:
   - While `low` is less than `high`, calculate the middle value (`mid`).
   - Use the helper function `isPossibleBouquets` to check if it\'s possible to make `m` bouquets within `mid` days.
     - If possible, adjust `high` to `mid`.
     - Otherwise, adjust `low` to `mid + 1`.

4. **Helper Function (`isPossibleBouquets`)**:
   - Iterate through the `bloomDay` array, counting consecutive flowers that have bloomed on or before the given `day`.
   - Track the number of valid bouquets formed.
   - Return `true` if the required number of bouquets (`m`) can be formed, otherwise `false`.

**Step by Step Explanation**

**Example:**
- Input: `bloomDay = [1, 10, 3, 10, 2]`, `m = 3`, `k = 1`
- Output: `3`

We need to make 3 bouquets, each containing 1 adjacent flower. Here\u2019s how we can approach the problem:

**Steps**

1. **Binary Search Setup:**
    - We use binary search to find the minimum number of days. We initialize `low` to 1 (minimum possible day) and `high` to the maximum value in `bloomDay`.

2. **Helper Function - `canMakeBouquets`:**
    - This function checks if we can make `m` bouquets in a given number of days (`day`). It iterates through `bloomDay` and counts the number of flowers that can be used to make bouquets.

3. **Binary Search Process:**
    - We perform binary search by calculating the middle day (`mid`). We then use `canMakeBouquets` to check if we can make the required bouquets in `mid` days.
    - If we can make the bouquets, we search in the left half (days fewer than `mid`).
    - If we cannot make the bouquets, we search in the right half (days more than `mid`).

**Tables for Better Understanding**

**Binary Search Table:**

| Iteration | `low` | `high` | `mid` | Can Make Bouquets in `mid` days? | Update `low` or `high` |
|-----------|-------|--------|-------|----------------------------------|------------------------|
| 1         | 1     | 10     | 5     | Yes                               | `high = mid` (5)    |
| 2         | 1     | 5     | 3     | Yes                               | `high = mid` (3)    |
| 3         | 1    | 3     | 2     | No                               | `low = mid + 1` (3)   |

**Helper Function Table (`canMakeBouquets`):**

| Day (`mid`) | Flower | Can Use Flower? | Bouquets Formed | Total Bouquets |
|-------------|--------|-----------------|-----------------|----------------|
| 3           | 1      | Yes             | 1               | 1              |
| 3           | 10     | No              | 0               | 1              |
| 3           | 3      | Yes             | 1               | 2              |
| 3           | 10     | No              | 0               | 2              |
| 3           | 2      | Yes             | 1               | 3              |

**Complexity**

- **Time Complexity**:
  - The binary search runs in `O(log(max_day))`, where `max_day` is \\(10^9\\).
  - The `isPossibleBouquets` function runs in `(O(n)`, where `n` is the length of the `bloomDay` array.
  - Overall time complexity is `(O(n log(max_day)))`.

- **Space Complexity**:
  - The space complexity is `O(1)` as we are not using any additional data structures that scale with input size.

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-days-to-make-m-bouquets/solutions/5334702/)_

```java
import java.util.*;

public class Solution1482_MinimumNumberOfDaysToMakeMBouquets {

    // Return the number of maximum bouquets that can be made on day mid.
    private int getNumOfBouquets(int[] bloomDay, int mid, int k) {
        int numOfBouquets = 0;
        int count = 0;

        for (int i = 0; i < bloomDay.length; i++) {
            // If the flower is bloomed, add to the set. Else reset the count.
            if (bloomDay[i] <= mid) {
                count++;
            } else {
                count = 0;
            }

            if (count == k) {
                numOfBouquets++;
                count = 0;
            }
        }

        return numOfBouquets;
    }

    public int minDays(int[] bloomDay, int m, int k) {
        int start = 0;
        int end = 0;
        for (int day : bloomDay) {
            end = Math.max(end, day);
        }

        int minDays = -1;
        while (start <= end) {
            int mid = (start + end) / 2;

            if (getNumOfBouquets(bloomDay, mid, k) >= m) {
                minDays = mid;
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return minDays;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1482_MinimumNumberOfDaysToMakeMBouquetsTest.java`](../../../../../../test/java/leetcode/binary_search/lc_1482_minimum_number_of_days_to_make_m_bouquets/java/Solution1482_MinimumNumberOfDaysToMakeMBouquetsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
