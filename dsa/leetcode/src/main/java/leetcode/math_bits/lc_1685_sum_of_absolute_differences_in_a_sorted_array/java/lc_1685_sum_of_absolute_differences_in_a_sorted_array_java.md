<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1685 — Sum of Absolute Differences in a Sorted Array

### *Bit Manipulation & Math · Array, Math, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1685** | 🟡 Medium | Array, Math, Prefix Sum | [`Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach1.java`](./Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach1.java) · [`Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach2.java`](./Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach2.java) · [`Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach3.java`](./Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/sum-of-absolute-differences-in-a-sorted-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` sorted in **non-decreasing** order.

Build and return _an integer array_`result` _with the same length as_`nums` _such that_`result[i]`_is equal to the**summation of absolute differences** between _`nums[i]`_and all the other elements in the array._

In other words, `result[i]` is equal to `sum(|nums[i]-nums[j]|)` where `0 <= j < nums.length` and `j != i` (**0-indexed**).

**Example 1:**
    
    
    **Input:** nums = [2,3,5]
    **Output:** [4,3,5]
    **Explanation:** Assuming the arrays are 0-indexed, then
    result[0] = |2-2| + |2-3| + |2-5| = 0 + 1 + 3 = 4,
    result[1] = |3-2| + |3-3| + |3-5| = 1 + 0 + 2 = 3,
    result[2] = |5-2| + |5-3| + |5-5| = 3 + 2 + 0 = 5.
    

**Example 2:**
    
    
    **Input:** nums = [1,4,6,8,10]
    **Output:** [24,15,13,15,21]
    

**Constraints:**

  * `2 <= nums.length <= 10^5`
  * `1 <= nums[i] <= nums[i + 1] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach1.java`](./Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach1.java)

```java
import java.util.*;

public class Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach1 {
    public int[] getSumAbsoluteDifferences(int[] nums) {
        int n = nums.length;
        int[] prefix = new int[n];
        prefix[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }
        
        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            int leftSum = prefix[i] - nums[i];
            int rightSum = prefix[n - 1] - prefix[i];
            
            int leftCount = i;
            int rightCount = n - 1 - i;
            
            int leftTotal = leftCount * nums[i] - leftSum;
            int rightTotal = rightSum - rightCount * nums[i];
            
            ans[i] = leftTotal + rightTotal;
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach2.java`](./Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach2.java)

```java
import java.util.*;

public class Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach2 {
    public int[] getSumAbsoluteDifferences(int[] nums) {
        int n = nums.length;
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }
        
        int leftSum = 0;
        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            int rightSum = totalSum - leftSum - nums[i];
            
            int leftCount = i;
            int rightCount = n - 1 - i;
            
            int leftTotal = leftCount * nums[i] - leftSum;
            int rightTotal = rightSum - rightCount * nums[i];
            
            ans[i] = leftTotal + rightTotal;
            leftSum += nums[i];
        }
        
        return ans;
    }
}
```

### 💡 Approach 3: Prefix Sum with Mathematical Formula — O(n) Time, O(n) Space, Optimal — [`Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach3.java`](./Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach3.java)

#### 📝 Explanation

**Intuition**

For each element `nums[i]`, we need to calculate the sum of absolute differences with all other elements. The naive approach would be O(n²) - iterate through all pairs.

However, since the array is **sorted**, we can exploit a key insight: all elements to the left of `nums[i]` are smaller (or equal), and all elements to the right are larger (or equal). This means:
- For left elements: `|nums[i] - nums[j]| = nums[i] - nums[j]` (no absolute value needed)
- For right elements: `|nums[i] - nums[j]| = nums[j] - nums[i]`

Using **prefix sums**, we can calculate the sum of all left elements and right elements in O(1) time, allowing us to solve this in a single pass.

**Approach**

1. **Build Prefix Sum Array**: Create `pref[i]` where `pref[i] = nums[0] + nums[1] + ... + nums[i]`. This allows us to quickly calculate sum of any subarray.

2. **For Each Index i**: Calculate the result using the formula:

3. **Left Sum Calculation**:
   - Sum of left elements: `leftSum = pref[i-1]` (sum of nums[0] to nums[i-1])
   - Number of left elements: `i`
   - Sum of differences: `i * nums[i] - leftSum`
   - This works because: `(nums[i] - nums[0]) + (nums[i] - nums[1]) + ... = i * nums[i] - (nums[0] + nums[1] + ...)`

4. **Right Sum Calculation**:
   - Sum of right elements: `rightSum = pref[n-1] - pref[i]` (sum of nums[i+1] to nums[n-1])
   - Number of right elements: `n - i - 1`
   - Sum of differences: `rightSum - (n - i - 1) * nums[i]`

5. **Combined Formula**:

**Complexity**

- **Time complexity**: $$O(n)$$
  - Building prefix sum array: $$O(n)$$
  - Single pass to calculate results: $$O(n)$$
  - Total: $$O(n)$$

- **Space complexity**: $$O(n)$$
  - Prefix sum array: $$O(n)$$
  - Result array: $$O(n)$$ (required by problem, doesn't count as extra space)

**Example Walkthrough**

For `nums = [2, 3, 5]`:

**Prefix sum**: `pref = [2, 5, 10]`

**For i = 0** (nums[0] = 2):
- left = 0, right = 10 - 2 = 8
- result[0] = 8 - 0 + (0 - 3 + 1) * 2 = 8 - 4 = 4
- Verification: |2-2| + |2-3| + |2-5| = 0 + 1 + 3 = 4 ✓

**For i = 1** (nums[1] = 3):
- left = 2, right = 10 - 5 = 5
- result[1] = 5 - 2 + (2 - 3 + 1) * 3 = 3 + 0 = 3
- Verification: |3-2| + |3-3| + |3-5| = 1 + 0 + 2 = 3 ✓

**For i = 2** (nums[2] = 5):
- left = 5, right = 10 - 10 = 0
- result[2] = 0 - 5 + (4 - 3 + 1) * 5 = -5 + 10 = 5
- Verification: |5-2| + |5-3| + |5-5| = 3 + 2 + 0 = 5 ✓

Result: `[4, 3, 5]`

**Key Insights**

- **Sorted Array Property**: Eliminates need for absolute values by knowing relative positions
- **Prefix Sum**: Allows O(1) range sum queries
- **Mathematical Formula**: Combines left and right contributions elegantly
- **Single Pass**: Only one loop needed after building prefix sum

_Explanation source: [original post](https://leetcode.com/problems/sum-of-absolute-differences-in-a-sorted-array/solutions/8640948/)_

```java
import java.util.*;

public class Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach3 {
    public int[] getSumAbsoluteDifferences(int[] nums) {
        int n = nums.length;
        int[] pref = new int[n];
        pref[0] = nums[0];
        
        for (int i = 1; i < n; i++) {
            pref[i] = pref[i - 1] + nums[i];
        }
        
        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            int left = 0;
            if (i > 0) {
                left = pref[i - 1];
            }
            int right = pref[n - 1] - pref[i];
            ans[i] = right - left + (2 * i - n + 1) * nums[i];
        }
        
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1685_sum_of_absolute_differences_in_a_sorted_array/java/Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach1Test.java)
- [`Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1685_sum_of_absolute_differences_in_a_sorted_array/java/Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach2Test.java)
- [`Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_1685_sum_of_absolute_differences_in_a_sorted_array/java/Solution1685_SumOfAbsoluteDifferencesInASortedArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
