<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1558 — Minimum Numbers of Function Calls to Make Target Array

### *Bit Manipulation & Math · Array, Greedy, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1558** | 🟡 Medium | Array, Greedy, Bit Manipulation | [`Solution1558_MinimumNumbersOfFunctionCallsToMakeTargetArray_Approach1.java`](./Solution1558_MinimumNumbersOfFunctionCallsToMakeTargetArray_Approach1.java) · [`Solution1558_MinimumNumbersOfFunctionCallsToMakeTargetArray_Approach2.java`](./Solution1558_MinimumNumbersOfFunctionCallsToMakeTargetArray_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-numbers-of-function-calls-to-make-target-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`. You have an integer array `arr` of the same length with all values set to `0` initially. You also have the following `modify` function:

![](./images/lc_1558_minimum_numbers_of_function_calls_to_make_target_array_img1.png)

You want to use the modify function to convert `arr` to `nums` using the minimum number of calls.

Return _the minimum number of function calls to make_`nums` _from_`arr`.

The test cases are generated so that the answer fits in a **32-bit** signed integer.

**Example 1:**
    
    
    **Input:** nums = [1,5]
    **Output:** 5
    **Explanation:** Increment by 1 (second element): [0, 0] to get [0, 1] (1 operation).
    Double all the elements: [0, 1] -> [0, 2] -> [0, 4] (2 operations).
    Increment by 1 (both elements)  [0, 4] -> [1, 4] -> **[1, 5]** (2 operations).
    Total of operations: 1 + 2 + 2 = 5.
    

**Example 2:**
    
    
    **Input:** nums = [2,2]
    **Output:** 3
    **Explanation:** Increment by 1 (both elements) [0, 0] -> [0, 1] -> [1, 1] (2 operations).
    Double all the elements: [1, 1] -> **[2, 2]** (1 operation).
    Total of operations: 2 + 1 = 3.
    

**Example 3:**
    
    
    **Input:** nums = [4,2,5]
    **Output:** 6
    **Explanation:** (initial)[0,0,0] -> [1,0,0] -> [1,0,1] -> [2,0,2] -> [2,1,2] -> [4,2,4] -> **[4,2,5]**(nums).
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `0 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: brute force|| do as stated in problem — [`Solution1558_MinimumNumbersOfFunctionCallsToMakeTargetArray_Approach1.java`](./Solution1558_MinimumNumbersOfFunctionCallsToMakeTargetArray_Approach1.java)

```java
import java.util.*;

public class Solution1558_MinimumNumbersOfFunctionCallsToMakeTargetArray_Approach1 {
    public int minOperations(int[] nums) {
        //make everyone even and divide;
        int ans =0;
        int n= nums.length;
        while(true){
            boolean greater=false;
            for(int i=0;i<n;i++){
                if(nums[i]%2!=0){nums[i]--;ans++;}
            }
            for(int i=0;i<n;i++){
                nums[i]/=2;
                if(nums[i]>0)greater=true;
            }
            ans++;
            if(!greater)break;
        }
        return ans-1;// -1 for the all zero case
    }
}
```

### 💡 Approach 2: 🧩 Elegant Bit-Level Greedy — 0ms O(n log M) — [`Solution1558_MinimumNumbersOfFunctionCallsToMakeTargetArray_Approach2.java`](./Solution1558_MinimumNumbersOfFunctionCallsToMakeTargetArray_Approach2.java)

#### 📝 Explanation

**Intuition**

To transform a zero-initialized array into `nums` using only two operations—`increment(i)` and `double()`—we can think in reverse: how is each number in `nums` built up from 0?

Every `1` bit in a number requires an `increment`, and to build the structure of the number (i.e., shift bits to the left), we need `double` operations. So:
- Each `1` bit contributes one `increment`.
- The highest bit position (i.e., floor of log₂(num)) tells us how many `double` operations are needed to reach that number.

**Approach**

Loop through every number in `nums`:
- For each number, count how many bits are `1` using `% 2` repeatedly — this counts how many `increment` operations are needed.
- At the same time, use `log2(num)` to estimate how many `double` operations are needed. Keep track of the **maximum** `log2(num)` among all elements since `double()` is applied to the whole array and only as many times as needed for the largest number.

Finally, return the sum of all `increment` operations and the largest required number of `double` operations.

**Complexity**

- Time complexity: $$O(n \cdot \log M)$$
  Where \( n \) is the number of elements in `nums` and \( M \) is the maximum value in `nums`. Each number is reduced by dividing by 2 — logarithmic steps.

- Space complexity: $$O(1)$$

_Explanation source: [original post](https://leetcode.com/problems/minimum-numbers-of-function-calls-to-make-target-array/solutions/7016447/)_

```java
import java.util.*;

public class Solution1558_MinimumNumbersOfFunctionCallsToMakeTargetArray_Approach2 {
    public int minOperations(int[] nums) {
        int stepdouble = 0, stepadd = 0;
        for (int num : nums) {
            int x = (int) (Math.log(num)/Math.log(2));
            if (x > stepdouble) stepdouble = x ;
            int cur = 0;
            while (num != 0) {
                stepadd += num % 2;
                num/=2;
            }
            
        }
        return stepadd + stepdouble;
    
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1558_MinimumNumbersOfFunctionCallsToMakeTargetArray_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1558_minimum_numbers_of_function_calls_to_make_target_array/java/Solution1558_MinimumNumbersOfFunctionCallsToMakeTargetArray_Approach1Test.java)
- [`Solution1558_MinimumNumbersOfFunctionCallsToMakeTargetArray_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1558_minimum_numbers_of_function_calls_to_make_target_array/java/Solution1558_MinimumNumbersOfFunctionCallsToMakeTargetArray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
