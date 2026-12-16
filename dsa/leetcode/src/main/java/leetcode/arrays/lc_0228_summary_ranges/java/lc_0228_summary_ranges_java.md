<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #228 — Summary Ranges

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#228** | 🟢 Easy | Array | [`Solution0228_SummaryRanges_Approach1.java`](./Solution0228_SummaryRanges_Approach1.java) · [`Solution0228_SummaryRanges_Approach2.java`](./Solution0228_SummaryRanges_Approach2.java) | [Open Problem](https://leetcode.com/problems/summary-ranges/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **sorted unique** integer array `nums`.

A **range** `[a,b]` is the set of all integers from `a` to `b` (inclusive).

Return _the**smallest sorted** list of ranges that **cover all the numbers in the array exactly**_. That is, each element of `nums` is covered by exactly one of the ranges, and there is no integer `x` such that `x` is in one of the ranges but not in `nums`.

Each range `[a,b]` in the list should be output as:

  * `"a->b"` if `a != b`
  * `"a"` if `a == b`



**Example 1:**
    
    
    **Input:** nums = [0,1,2,4,5,7]
    **Output:** ["0->2","4->5","7"]
    **Explanation:** The ranges are:
    [0,2] --> "0->2"
    [4,5] --> "4->5"
    [7,7] --> "7"
    

**Example 2:**
    
    
    **Input:** nums = [0,2,3,4,6,8,9]
    **Output:** ["0","2->4","6","8->9"]
    **Explanation:** The ranges are:
    [0,0] --> "0"
    [2,4] --> "2->4"
    [6,6] --> "6"
    [8,9] --> "8->9"
    

**Constraints:**

  * `0 <= nums.length <= 20`
  * `-2^31 <= nums[i] <= 2^31 - 1`
  * All the values of `nums` are **unique**.
  * `nums` is sorted in ascending order.

---

## ☕ Java Solutions

### 💡 Approach 1: [Beats 100%🔥] | Two Pointers Explanation🚀 | Java, C++, Python, JavaScript — [`Solution0228_SummaryRanges_Approach1.java`](./Solution0228_SummaryRanges_Approach1.java)

#### 📝 Explanation

**🧠 Intuition**

The problem is to find contiguous ranges in a sorted array of unique integers. We can solve this efficiently with a **two-pointer** approach. We use a pointer to mark the start of a range and another to expand and find the end. Since the array is sorted, we can simply check if the next number is consecutive. When the sequence breaks, we have found a complete range, which we then add to our result list.

-----

**🚀 Approach**

1.  Initialize a `result` list and two pointers: `start` at index `0` and `end` at index `0`.
2.  Iterate with the `end` pointer through the array.
3.  Inside the loop, check if `nums[end]` is equal to `nums[end - 1] + 1`. If it is, continue to the next element.
4.  If the sequence is broken, the range is from `nums[start]` to `nums[end-1]`. Add this range to the result list. Handle the case where the range is a single number.
5.  After adding the range, update `start` to `end` to begin a new range.
6.  A special case is the last range, which must be added after the loop terminates.

-----

**📈 Complexity**

  - **Time complexity:** *`O(n)`* — We perform a single pass through the array.
  - **Space complexity:** *`O(1)`* — The extra space used is for pointers and variables, which is constant.

-----

**Please Upvote ⬆️ if it helped\!**

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/summary-ranges/solutions/7171642/)_

```java
import java.util.*;

import java.util.ArrayList;
import java.util.List;

public class Solution0228_SummaryRanges_Approach1 {
    public List<String> summaryRanges(int[] nums) {
        List<String> result = new ArrayList<>();
        if (nums.length == 0) {
            return result;
        }
        
        int i = 0;
        while (i < nums.length) {
            int start = nums[i];
            int j = i;
            // Expand the range as long as elements are consecutive
            while (j + 1 < nums.length && nums[j + 1] == nums[j] + 1) {
                j++;
            }
            
            // Format the range string
            if (nums[j] == start) {
                result.add(String.valueOf(start));
            } else {
                result.add(start + "->" + nums[j]);
            }
            
            // Move to the next potential start of a range
            i = j + 1;
        }
        return result;
    }
}
```

### 💡 Approach 2: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ || — [`Solution0228_SummaryRanges_Approach2.java`](./Solution0228_SummaryRanges_Approach2.java)

#### 📝 Explanation

**Intuition**

Given a sorted and unique array of integers, we need to find continuous ranges and return a list of formatted ranges. The approach focuses on identifying the start and end of each contiguous sequence, then formatting these ranges based on whether they contain one or more elements.

---

**Approach**

1. **Initialization**: Start by iterating over the array. Maintain two pointers or variables:
   - `start` to track the beginning of a potential range.
   - `end` to determine the end of the current contiguous range.

2. **Iteration**:
   - Traverse through the array and check if the current number is consecutive to the previous one.
   - If it is not consecutive, close the current range and start a new one.

3. **Range Formatting**:
   - If `start == end`, the range consists of a single number.
   - Otherwise, format it as `start->end`.

4. **Edge Cases**:
   - Handle empty arrays.
   - Handle arrays with only one element.

---

**Algorithm Steps**

1. Initialize `start` to the first element of `nums`.
2. Iterate through `nums`:
   - If a gap between `nums[i]` and `nums[i-1]` exists, record the range `[start, nums[i-1]]` and reset `start` to `nums[i]`.
3. At the end of the loop, add the final range.
4. Return the formatted ranges.

---

**C++**

---

**Java**

---

**Python**

---

**Complexity Analysis**

- **Time Complexity**: O(n), where n is the length of `nums`. Each element is visited once.
- **Space Complexity**: O(1) for constant space usage apart from the result.

---

**Explanation of Logic**

- **Contiguous Detection**: The key is to check if the current number is not consecutive with the previous one (`nums[i] != nums[i-1] + 1`). If so, we finalize the current range.
- **Efficient Range Storage**: Directly push a single number or a range into the result list using minimal conditions. This ensures simplicity and clarity.

_Explanation source: [original post](https://leetcode.com/problems/summary-ranges/solutions/6116130/)_

```java
import java.util.*;

import java.util.ArrayList;
import java.util.List;

public class Solution0228_SummaryRanges_Approach2 {
    public List<String> summaryRanges(int[] nums) {
        List<String> result = new ArrayList<>();
        if (nums.length == 0) return result;

        int start = nums[0];
        for (int i = 1; i <= nums.length; i++) {
            if (i == nums.length || nums[i] != nums[i - 1] + 1) {
                if (start == nums[i - 1]) {
                    result.add(String.valueOf(start));
                } else {
                    result.add(start + "->" + nums[i - 1]);
                }
                if (i < nums.length) start = nums[i];
            }
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0228_SummaryRanges_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_0228_summary_ranges/java/Solution0228_SummaryRanges_Approach1Test.java)
- [`Solution0228_SummaryRanges_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_0228_summary_ranges/java/Solution0228_SummaryRanges_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
