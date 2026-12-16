<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1526 — Minimum Number of Increments on Subarrays to Form a Target Array

### *Dynamic Programming · Array, Dynamic Programming, Stack, Greedy, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1526** | 🔴 Hard | Array, Dynamic Programming, Stack, Greedy, Monotonic Stack | [`Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach1.java`](./Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach1.java) · [`Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach2.java`](./Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach2.java) · [`Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach3.java`](./Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-increments-on-subarrays-to-form-a-target-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `target`. You have an integer array `initial` of the same size as `target` with all elements initially zeros.

In one operation you can choose **any** subarray from `initial` and increment each value by one.

Return _the minimum number of operations to form a_`target` _array from_`initial`.

The test cases are generated so that the answer fits in a 32-bit integer.

**Example 1:**
    
    
    **Input:** target = [1,2,3,2,1]
    **Output:** 3
    **Explanation:** We need at least 3 operations to form the target array from the initial array.
    [**_0,0,0,0,0_**] increment 1 from index 0 to 4 (inclusive).
    [1,**_1,1,1_** ,1] increment 1 from index 1 to 3 (inclusive).
    [1,2,**_2_** ,2,1] increment 1 at index 2.
    [1,2,3,2,1] target array is formed.
    

**Example 2:**
    
    
    **Input:** target = [3,1,1,2]
    **Output:** 4
    **Explanation:** [**_0,0,0,0_**] -> [1,1,1,**_1_**] -> [**_1_** ,1,1,2] -> [**_2_** ,1,1,2] -> [3,1,1,2]
    

**Example 3:**
    
    
    **Input:** target = [3,1,5,4,2]
    **Output:** 7
    **Explanation:** [**_0,0,0,0,0_**] -> [**_1_** ,1,1,1,1] -> [**_2_** ,1,1,1,1] -> [3,1,**_1,1,1_**] -> [3,1,**_2,2_** ,2] -> [3,1,**_3,3_** ,2] -> [3,1,**_4_** ,4,2] -> [3,1,5,4,2].
    

**Constraints:**

  * `1 <= target.length <= 10^5`
  * `1 <= target[i] <= 10^5`
  * ​​​​​​​The input is generated such that the answer fits inside a 32 bit integer.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach1.java`](./Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach1.java)

```java
import java.util.*;

public class Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach1 {

    public int minNumberOperations(int[] target) {
        int n = target.length;
        int ans = target[0];
        for (int i = 1; i < n; ++i) {
            ans += Math.max(target[i] - target[i - 1], 0);
        }
        return ans;
    }
}
```

### 💡 Approach 2: ✨Beats 💯% 🚀 |😉With Visualization🤔💭| Greedy⚡ — [`Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach2.java`](./Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach2.java)

#### 📝 Explanation

**Intuition**

**The array `target` represents required heights that must be built step by step.**

<details>
<summary>💡 Click for Hint</summary>

Only add if the current element is **larger than the previous one**.

</details>

1. We can increase any continuous segment by `1` per operation.
2. Each time the height increases from one element to the next, additional operations are needed to reach that new level.
3. When the height decreases or stays the same, no new operation is required.

Hence, the total number of operations is equal to the sum of all positive differences between consecutive elements in `target`.

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

1. Start with the first number and compare one by one with the adjacent number.
 why? -> to check `difference` or if `cur >previous`

2. Every time you see a number `bigger` than the `one before` it,
add the difference to your total effort.

3. Return total. (ans)
<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:$$O(n)$$ Why??? ->Single pass
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:$$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-increments-on-subarrays-to-form-a-target-array/solutions/7312115/)_

```java
import java.util.*;

public class Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach2 {
    public int minNumberOperations(int[] target) {
        int sum = target[0]; // start with first element
        for (int i = 1; i < target.length; i++) {
            // add increase only when current > previous
            if (target[i] > target[i - 1]) {
                sum += target[i] - target[i - 1];
            }
        }
        return sum; // total operations
    }
}
```

### 💡 Approach 3: adjacent_difference+accumulate vs 1 pass|beats 100% — [`Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach3.java`](./Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The question can be easily solved by the following formula:
$$
ans=t[0]+\sum_{i>0}\max(t[i]-t[i-1], 0)
$$
[Explain how to write the codes; please turn on the English subtitles  if necessary]
**Approach**

<!-- Describe your approach to solving the problem. -->
Several solutions.
1. the 1st one uses `adjacent_difference` to convert `target=[t[i] for i]` to the array `[t[0], t[1]-t[0], ...., t[i]-t[i-1],...,t[n-1]-t[n-2]]`
2. Then apply `accumulate` to the array with the lamba `[](int sum, int x){ return sum+=max(0,x);}`
3. 2nd solution is the easy loop version which is a 1-pass solution.
4. The 2nd C++ is the direct implementation of the formula given above
5. Add a Python 1-liner
6. Add a C code
7. Add a Java code
8. Add a Rust code
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(1)$
**Code adjacent_difference+accumulate|0ms**

**1 pass|C/C++0ms|Java 3ms|Rust 0ms**

**Python 1-liner**

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-increments-on-subarrays-to-form-a-target-array/solutions/7312093/)_

```java
import java.util.*;

public class Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach3 {
    public int minNumberOperations(int[] target) {
        final int n=target.length;
        int ans=target[0];
        for(int i=1; i<n; i++)
            ans+=Math.max(target[i]-target[i-1], 0);
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1526_minimum_number_of_increments_on_subarrays_to_form_a_target_arr/java/Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach1Test.java)
- [`Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1526_minimum_number_of_increments_on_subarrays_to_form_a_target_arr/java/Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach2Test.java)
- [`Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1526_minimum_number_of_increments_on_subarrays_to_form_a_target_arr/java/Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
