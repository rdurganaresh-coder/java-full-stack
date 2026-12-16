<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1326 — Minimum Number of Taps to Open to Water a Garden

### *Dynamic Programming · Array, Dynamic Programming, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1326** | 🔴 Hard | Array, Dynamic Programming, Greedy | [`Solution1326_MinimumNumberOfTapsToOpenToWaterAGarden.java`](./Solution1326_MinimumNumberOfTapsToOpenToWaterAGarden.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-taps-to-open-to-water-a-garden/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is a one-dimensional garden on the x-axis. The garden starts at the point `0` and ends at the point `n`. (i.e., the length of the garden is `n`).

There are `n + 1` taps located at points `[0, 1, ..., n]` in the garden.

Given an integer `n` and an integer array `ranges` of length `n + 1` where `ranges[i]` (0-indexed) means the `i-th` tap can water the area `[i - ranges[i], i + ranges[i]]` if it was open.

Return _the minimum number of taps_ that should be open to water the whole garden, If the garden cannot be watered return **-1**.

**Example 1:**

![](./images/lc_1326_minimum_number_of_taps_to_open_to_water_a_garden_img1.png)
    
    
    **Input:** n = 5, ranges = [3,4,1,1,0,0]
    **Output:** 1
    **Explanation:** The tap at point 0 can cover the interval [-3,3]
    The tap at point 1 can cover the interval [-3,5]
    The tap at point 2 can cover the interval [1,3]
    The tap at point 3 can cover the interval [2,4]
    The tap at point 4 can cover the interval [4,4]
    The tap at point 5 can cover the interval [5,5]
    Opening Only the second tap will water the whole garden [0,5]
    

**Example 2:**
    
    
    **Input:** n = 3, ranges = [0,0,0,0]
    **Output:** -1
    **Explanation:** Even if you activate all the four taps you cannot water the whole garden.
    

**Constraints:**

  * `1 <= n <= 10^4`
  * `ranges.length == n + 1`
  * `0 <= ranges[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: 【Video】Beat 95% solution with Python, JavaScript, Java and C++ — [`Solution1326_MinimumNumberOfTapsToOpenToWaterAGarden.java`](./Solution1326_MinimumNumberOfTapsToOpenToWaterAGarden.java)

#### 📝 Explanation

**Intuition**

The most important idea to solve this question is to utilize the concept of dynamic programming by transforming the tap ranges into intervals. This allows you to efficiently determine the coverage of each tap and select the optimal intervals to minimize the number of taps required to water the entire garden. The key steps involve creating intervals, updating coverage and farthest reachable endpoints, and efficiently iterating through the intervals to find the solution.

---

**Solution Video**

**Please subscribe to my channel from here. I have 253 videos as of August 31th, 2023.**

**In the video, the steps of approach below are visualized using diagrams and drawings. I'm sure you understand the solution easily!**

**⭐️ Don't forget to subscribe to my channel!**

---

**Approach**

This is based on Python. Other might be different a bit.

1. **Initialization of Variables**
   - `max_range` array is initialized with zeros to keep track of the maximum right endpoint for each left endpoint.

2. **Creating Intervals and Filling `max_range`**
   - Iterate through the `ranges` list.
   - Calculate the left and right endpoints of the interval based on the current index and the tap's range.
   - Update `max_range` at the `left` position with the maximum value between its current value and `right`.

3. **Initialization of Pointers and Counters**
   - Initialize `end`, `farthest`, and `taps` to 0. `i` is initialized to 0.

4. **Iterate Until the Garden is Covered**
   - While `end` (rightmost point reached so far) is less than `n` (the total length of the garden):
     - Start an inner loop that iterates while `i` is less than or equal to `end`.
       - Update `farthest` to be the maximum between its current value and `max_range[i]`.
       - Increment `i` to move through the intervals.

5. **Check Coverage**
   - If `farthest` is less than or equal to `end`, it means we couldn't extend the coverage further, and we return -1 as it's not possible to cover the entire garden.

6. **Extend Coverage and Increment Tap Count**
   - Update `end` to `farthest` to extend the coverage.
   - Increment `taps` to count the number of taps used.

7. **Return the Minimum Taps Required**
   - Once the while loop completes (meaning the entire garden is covered), return the value of `taps` as the minimum number of taps required.

**Complexity**

- Time complexity: O(n)

- Space complexity: O(n)

---

Thank you for reading my post.

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-taps-to-open-to-water-a-garden/solutions/6280247/)_

```java
import java.util.*;

public class Solution1326_MinimumNumberOfTapsToOpenToWaterAGarden {
    public int minTaps(int n, int[] ranges) {
        int[] maxRange = new int[n + 1];
        
        for (int i = 0; i < ranges.length; i++) {
            int left = Math.max(0, i - ranges[i]);
            int right = Math.min(n, i + ranges[i]);
            maxRange[left] = Math.max(maxRange[left], right);
        }
        
        int end = 0;
        int farthest = 0;
        int taps = 0;
        int i = 0;
        
        while (end < n) {
            while (i <= end) {
                farthest = Math.max(farthest, maxRange[i]);
                i++;
            }
            
            if (farthest <= end) {
                return -1;  // Unable to cover the entire garden
            }
            
            end = farthest;
            taps++;
        }
        
        return taps;        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1326_MinimumNumberOfTapsToOpenToWaterAGardenTest.java`](../../../../../../test/java/leetcode/dp/lc_1326_minimum_number_of_taps_to_open_to_water_a_garden/java/Solution1326_MinimumNumberOfTapsToOpenToWaterAGardenTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
