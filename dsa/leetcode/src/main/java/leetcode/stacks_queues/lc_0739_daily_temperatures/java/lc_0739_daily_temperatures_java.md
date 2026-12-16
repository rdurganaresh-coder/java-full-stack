<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #739 — Daily Temperatures

### *Stacks & Queues · Array, Stack, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#739** | 🟡 Medium | Array, Stack, Monotonic Stack | [`Solution0739_DailyTemperatures.java`](./Solution0739_DailyTemperatures.java) | [Open Problem](https://leetcode.com/problems/daily-temperatures/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of integers `temperatures` represents the daily temperatures, return _an array_ `answer` _such that_ `answer[i]` _is the number of days you have to wait after the_ `i^th` _day to get a warmer temperature_. If there is no future day for which this is possible, keep `answer[i] == 0` instead.

**Example 1:**
    
    
    **Input:** temperatures = [73,74,75,71,69,72,76,73]
    **Output:** [1,1,4,2,1,1,0,0]
    

**Example 2:**
    
    
    **Input:** temperatures = [30,40,50,60]
    **Output:** [1,1,1,0]
    

**Example 3:**
    
    
    **Input:** temperatures = [30,60,90]
    **Output:** [1,1,0]
    

**Constraints:**

  * `1 <= temperatures.length <= 10^5`
  * `30 <= temperatures[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0739_DailyTemperatures.java`](./Solution0739_DailyTemperatures.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The goal is to find the number of days one has to wait until a warmer day for each given day\'s temperature. This can be efficiently solved using a stack.

**Approach**

- Initialize an array `results` to store the number of days until a warmer day for each day\'s temperature.
- Initialize an empty stack to keep track of indices.
- Iterate through each temperature in the array.
  - While the stack is not empty and the current temperature is greater than the temperature at the index on the top of the stack:
    - Update the result for the index at the top of the stack with the difference between the current index and the index on the top of the stack.
    - Pop the index from the stack.
  - Push the current index onto the stack.
- After the iteration, the `results` array contains the number of days until a warmer day for each given day.

**Complexity**

- Time complexity: $$O(n)$$, where n is the number of temperatures.
- Space complexity: $$O(n)$$, as the stack can have at most n elements.

**UPVOTE iF THiS WAS HELPFUL :)**

_Explanation source: [original post](https://leetcode.com/problems/daily-temperatures/solutions/4651723/)_

```java
import java.util.*;

public class Solution0739_DailyTemperatures {

    public int[] dailyTemperatures(int[] temperatures) {
        int[] ans = new int[temperatures.length];
        Stack<Integer> stack = new Stack<>();
        for (int currDay = 0; currDay < temperatures.length; currDay++) {
            while (
                !stack.isEmpty() &&
                temperatures[currDay] > temperatures[stack.peek()]
            ) {
                int prevDay = stack.pop();
                ans[prevDay] = currDay - prevDay;
            }
            stack.add(currDay);
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0739_DailyTemperaturesTest.java`](../../../../../../test/java/leetcode/stacks_queues/lc_0739_daily_temperatures/java/Solution0739_DailyTemperaturesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
