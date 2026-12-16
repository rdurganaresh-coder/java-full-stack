<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #539 — Minimum Time Difference

### *Bit Manipulation & Math · Array, Math, String, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#539** | 🟡 Medium | Array, Math, String, Sorting | [`Solution0539_MinimumTimeDifference_Approach1.java`](./Solution0539_MinimumTimeDifference_Approach1.java) · [`Solution0539_MinimumTimeDifference_Approach2.java`](./Solution0539_MinimumTimeDifference_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-time-difference/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a list of 24-hour clock time points in **"HH:MM"** format, return _the minimum**minutes** difference between any two time-points in the list_. 

**Example 1:**
    
    
    **Input:** timePoints = ["23:59","00:00"]
    **Output:** 1
    

**Example 2:**
    
    
    **Input:** timePoints = ["00:00","23:59","00:00"]
    **Output:** 0
    

**Constraints:**

  * `2 <= timePoints.length <= 2 * 10^4`
  * `timePoints[i]` is in the format **"HH:MM"**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0539_MinimumTimeDifference_Approach1.java`](./Solution0539_MinimumTimeDifference_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

**To watch the video please click on "Watch On Youtube" option  available the left bottom corner of the thumbnail.**

<!-- **If you want a video for this question please write in the comments** -->

Follow me on Instagram : https://www.instagram.com/divyansh.nishad/

---

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem is to find the minimum difference between any two time points in a list of times given in "HH:MM" format. To solve this problem, you need to consider that the times wrap around from "23:59" to "00:00" (effectively forming a circular timeline).

**Approach**

<!-- Describe your approach to solving the problem. -->
1. **Convert Time to Minutes:**
   Convert each time point from "HH:MM" format to the number of minutes since midnight. This simplifies the comparison of time differences to just integer subtraction.

2. **Sort the Time Points:**
   After converting times to minutes, sort these minutes. The reason for sorting is that the minimum difference between any two times in a circular timeline will be between adjacent elements in the sorted list.

3. **Calculate Differences:**
   Compute the difference between each pair of adjacent elements in the sorted list. This step finds the minimum difference between consecutive times.

4. **Consider Circular Nature:**
   Since the times are on a 24-hour circular clock, you must also consider the difference between the last time and the first time (after wrapping around midnight).

5. **Return Minimum Difference:**
   The result is the smallest difference found among adjacent pairs and the circular wrap-around difference.

**Step By Step Explanation**

**Example: Time Points**

Let\'s use the time points `["23:59", "00:00", "12:34"]` as an example to explain the solution.

**1. **Convert Time to Minutes**

First, convert each time point to the total number of minutes since midnight.

| Time Point | Hours (H) | Minutes (M) | Total Minutes (H * 60 + M) |
|------------|-----------|-------------|----------------------------|
| 23:59      | 23        | 59          | 23 * 60 + 59 = 1439        |
| 00:00      | 0         | 0           | 0 * 60 + 0 = 0             |
| 12:34      | 12        | 34          | 12 * 60 + 34 = 754         |

So, the minutes array will be `[1439, 0, 754]`.

**2. **Sort the Minutes**

Sort the minutes array in ascending order:

| Sorted Minutes |
|----------------|
| 0              |
| 754            |
| 1439           |

**3. **Calculate Differences Between Adjacent Elements**

Compute the difference between each pair of adjacent times in the sorted list:

| Pair         | Difference (Next - Current) |
|--------------|------------------------------|
| (0, 754)     | 754 - 0 = 754                |
| (754, 1439)  | 1439 - 754 = 685             |

**4. **Consider the Circular Difference**

Calculate the circular difference between the last and first element:

| Circular Difference Calculation  |
|----------------------------------|
| 24 * 60 - Last + First            |
| 1440 - 1439 + 0 = 1               |

Here\u2019s how this is calculated:
- Total minutes in a day = 1440
- Circular difference = 1440 - 1439 + 0 = 1

**5. **Find the Minimum Difference**

The minimum difference is the smallest value among the differences calculated:

| Differences           |
|-----------------------|
| 754 (between 0 and 754)    |
| 685 (between 754 and 1439) |
| 1 (circular difference)    |

So, the minimum difference is `1`.

**Complexity**

1. **Time Complexity:**
   - **Conversion to Minutes:** O(n) where n is the number of time points. Each time point is processed once to convert it to minutes.
   - **Sorting:** O(n log n). Sorting the list of time points in minutes.
   - **Finding Minimum Difference:** O(n). After sorting, you need to find the minimum difference by checking adjacent elements in the sorted list and the circular wrap-around difference.

   Overall, the time complexity is dominated by the sorting step, which is O(n log n).

2. **Space Complexity:**
   - **Storage for Minutes:** O(n). Storing the converted minutes in an array.
   - **Other Variables:** Constant space for variables used in computation.

   Overall, the space complexity is O(n) due to the array used to store the minutes.

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-difference/solutions/5792274/)_

```java
import java.util.*;

public class Solution0539_MinimumTimeDifference_Approach1 {

    public int findMinDifference(List<String> timePoints) {
        // convert input to minutes
        int[] minutes = new int[timePoints.size()];
        for (int i = 0; i < timePoints.size(); i++) {
            String time = timePoints.get(i);
            int h = Integer.parseInt(time.substring(0, 2));
            int m = Integer.parseInt(time.substring(3));
            minutes[i] = h * 60 + m;
        }

        // sort times in ascending order
        Arrays.sort(minutes);

        // find minimum difference across adjacent elements
        int ans = Integer.MAX_VALUE;
        for (int i = 0; i < minutes.length - 1; i++) {
            ans = Math.min(ans, minutes[i + 1] - minutes[i]);
        }

        // consider difference between last and first element
        return Math.min(
            ans,
            24 * 60 - minutes[minutes.length - 1] + minutes[0]
        );
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0539_MinimumTimeDifference_Approach2.java`](./Solution0539_MinimumTimeDifference_Approach2.java)

```java
import java.util.*;

public class Solution0539_MinimumTimeDifference_Approach2 {

    public int findMinDifference(List<String> timePoints) {
        // create buckets array for the times converted to minutes
        boolean[] minutes = new boolean[24 * 60];
        for (String time : timePoints) {
            int min =
                Integer.parseInt(time.substring(0, 2)) * 60 +
                Integer.parseInt(time.substring(3));
            if (minutes[min]) return 0;
            minutes[min] = true;
        }
        int prevIndex = Integer.MAX_VALUE;
        int firstIndex = Integer.MAX_VALUE;
        int lastIndex = Integer.MAX_VALUE;
        int ans = Integer.MAX_VALUE;

        // find differences between adjacent elements in sorted array
        for (int i = 0; i < 24 * 60; i++) {
            if (minutes[i]) {
                if (prevIndex != Integer.MAX_VALUE) {
                    ans = Math.min(ans, i - prevIndex);
                }
                prevIndex = i;
                if (firstIndex == Integer.MAX_VALUE) {
                    firstIndex = i;
                }
                lastIndex = i;
            }
        }

        return Math.min(ans, 24 * 60 - lastIndex + firstIndex);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0539_MinimumTimeDifference_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0539_minimum_time_difference/java/Solution0539_MinimumTimeDifference_Approach1Test.java)
- [`Solution0539_MinimumTimeDifference_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_0539_minimum_time_difference/java/Solution0539_MinimumTimeDifference_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
