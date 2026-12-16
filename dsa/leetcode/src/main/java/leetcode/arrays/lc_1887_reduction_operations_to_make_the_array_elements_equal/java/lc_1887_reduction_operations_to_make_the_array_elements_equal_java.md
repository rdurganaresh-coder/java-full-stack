<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1887 — Reduction Operations to Make the Array Elements Equal

### *Arrays, Hashing & Greedy · Array, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1887** | 🟡 Medium | Array, Sorting | [`Solution1887_ReductionOperationsToMakeTheArrayElementsEqual_Approach1.java`](./Solution1887_ReductionOperationsToMakeTheArrayElementsEqual_Approach1.java) · [`Solution1887_ReductionOperationsToMakeTheArrayElementsEqual_Approach2.java`](./Solution1887_ReductionOperationsToMakeTheArrayElementsEqual_Approach2.java) | [Open Problem](https://leetcode.com/problems/reduction-operations-to-make-the-array-elements-equal/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, your goal is to make all elements in `nums` equal. To complete one operation, follow these steps:

  1. Find the **largest** value in `nums`. Let its index be `i` (**0-indexed**) and its value be `largest`. If there are multiple elements with the largest value, pick the smallest `i`.
  2. Find the **next largest** value in `nums` **strictly smaller** than `largest`. Let its value be `nextLargest`.
  3. Reduce `nums[i]` to `nextLargest`.



Return _the number of operations to make all elements in_`nums` _equal_.

**Example 1:**
    
    
    **Input:** nums = [5,1,3]
    **Output:** 3
    **Explanation:** It takes 3 operations to make all elements in nums equal:
    1. largest = 5 at index 0. nextLargest = 3. Reduce nums[0] to 3. nums = [_3_ ,1,3].
    2. largest = 3 at index 0. nextLargest = 1. Reduce nums[0] to 1. nums = [_1_ ,1,3].
    3. largest = 3 at index 2. nextLargest = 1. Reduce nums[2] to 1. nums = [1,1,_1_].
    

**Example 2:**
    
    
    **Input:** nums = [1,1,1]
    **Output:** 0
    **Explanation:** All elements in nums are already equal.
    

**Example 3:**
    
    
    **Input:** nums = [1,1,2,2,3]
    **Output:** 4
    **Explanation:** It takes 4 operations to make all elements in nums equal:
    1. largest = 3 at index 4. nextLargest = 2. Reduce nums[4] to 2. nums = [1,1,2,2,_2_].
    2. largest = 2 at index 2. nextLargest = 1. Reduce nums[2] to 1. nums = [1,1,_1_ ,2,2].
    3. largest = 2 at index 3. nextLargest = 1. Reduce nums[3] to 1. nums = [1,1,1,_1_ ,2].
    4. largest = 2 at index 4. nextLargest = 1. Reduce nums[4] to 1. nums = [1,1,1,1,_1_].
    

**Constraints:**

  * `1 <= nums.length <= 5 * 10^4`
  * `1 <= nums[i] <= 5 * 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1887_ReductionOperationsToMakeTheArrayElementsEqual_Approach1.java`](./Solution1887_ReductionOperationsToMakeTheArrayElementsEqual_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

We sort the array, and go right-to-left, from largest to smallest.

If the current number is the same as the one before it, we do nothing. If the number before is different, we need to update all numbers on the right (`sz - j`).

**C++**

**Java**

_Explanation source: [original post](https://leetcode.com/problems/reduction-operations-to-make-the-array-elements-equal/solutions/1253877/)_

```java
import java.util.*;

public class Solution1887_ReductionOperationsToMakeTheArrayElementsEqual_Approach1 {
    public int reductionOperations(int[] nums) {
        Arrays.sort(nums);
        int ans = 0;
        int up = 0;
        
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[i - 1]) {
                up++;
            }
            
            ans += up;
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution1887_ReductionOperationsToMakeTheArrayElementsEqual_Approach2.java`](./Solution1887_ReductionOperationsToMakeTheArrayElementsEqual_Approach2.java)

```java
import java.util.*;

/*----------------------------------
  Time Complexity: O(n*log(n))
  Space Complexity: O(1)
-----------------------------------*/

public class Solution1887_ReductionOperationsToMakeTheArrayElementsEqual_Approach2 {
    public int reductionOperations(int[] nums) { 
        Arrays.sort(nums);
        int res = 0;

        for(int i = 1; i < nums.length; i++){
            if(nums[i] != nums[i-1])
                res += nums.length - i;
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1887_ReductionOperationsToMakeTheArrayElementsEqual_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1887_reduction_operations_to_make_the_array_elements_equal/java/Solution1887_ReductionOperationsToMakeTheArrayElementsEqual_Approach1Test.java)
- [`Solution1887_ReductionOperationsToMakeTheArrayElementsEqual_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1887_reduction_operations_to_make_the_array_elements_equal/java/Solution1887_ReductionOperationsToMakeTheArrayElementsEqual_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
