<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2012 — Sum of Beauty in the Array

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2012** | 🟡 Medium | Array | [`Solution2012_SumOfBeautyInTheArray_Approach1.java`](./Solution2012_SumOfBeautyInTheArray_Approach1.java) · [`Solution2012_SumOfBeautyInTheArray_Approach2.java`](./Solution2012_SumOfBeautyInTheArray_Approach2.java) · [`Solution2012_SumOfBeautyInTheArray_Approach3.java`](./Solution2012_SumOfBeautyInTheArray_Approach3.java) | [Open Problem](https://leetcode.com/problems/sum-of-beauty-in-the-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`. For each index `i` (`1 <= i <= nums.length - 2`) the **beauty** of `nums[i]` equals:

  * `2`, if `nums[j] < nums[i] < nums[k]`, for **all** `0 <= j < i` and for **all** `i < k <= nums.length - 1`.
  * `1`, if `nums[i - 1] < nums[i] < nums[i + 1]`, and the previous condition is not satisfied.
  * `0`, if none of the previous conditions holds.



Return _the**sum of beauty** of all _`nums[i]`_where_`1 <= i <= nums.length - 2`.

**Example 1:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** 2
    **Explanation:** For each index i in the range 1 <= i <= 1:
    - The beauty of nums[1] equals 2.
    

**Example 2:**
    
    
    **Input:** nums = [2,4,6,4]
    **Output:** 1
    **Explanation:** For each index i in the range 1 <= i <= 2:
    - The beauty of nums[1] equals 1.
    - The beauty of nums[2] equals 0.
    

**Example 3:**
    
    
    **Input:** nums = [3,2,1]
    **Output:** 0
    **Explanation:** For each index i in the range 1 <= i <= 1:
    - The beauty of nums[1] equals 0.
    

**Constraints:**

  * `3 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1:  Sum of Beauty in the Array — [`Solution2012_SumOfBeautyInTheArray_Approach1.java`](./Solution2012_SumOfBeautyInTheArray_Approach1.java)

#### 📝 Explanation

**Complexity**

- Time complexity:O(1)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/sum-of-beauty-in-the-array/solutions/6600318/)_

```java
import java.util.*;

public class Solution2012_SumOfBeautyInTheArray_Approach1 {
    public int sumOfBeauties(int[] nums) {
        int n = nums.length;
        int totalBeauty = 0;
        int minRight = Integer.MAX_VALUE;
        int[] minRightArr = new int[n];
        for(int i=n-1; i>=0; i--){
            minRight = Math.min(minRight, nums[i]);
            minRightArr[i] = minRight; 
        }
        int maxLeft = nums[0];
        for(int i = 1; i<n-1; i++){
            if(nums[i] > maxLeft && nums[i] < minRightArr[i+1]){
                totalBeauty += 2;
            }else if(nums[i-1] < nums[i] && nums[i] < nums[i+1]){
                totalBeauty += 1;
            }
            maxLeft = Math.max(maxLeft, nums[i]);
        }
        return totalBeauty;
    }
}
```

### 💡 Approach 2: 2012. Sum of Beauty in the Array - Solution — [`Solution2012_SumOfBeautyInTheArray_Approach2.java`](./Solution2012_SumOfBeautyInTheArray_Approach2.java)

#### 📝 Explanation

**Sum of Beauties**

**Problem Statement**

You are given an integer array `nums` of size `n`. For each element at index `i` (1 <= i <= n - 2), you determine its **beauty** as follows:

- Beauty is `2` if `nums[i - 1] < nums[i] < nums[i + 1]` **AND**
  - All previous elements are strictly smaller than `nums[i]`, and
  - All subsequent elements are strictly larger than `nums[i]`.

- Beauty is `1` if only `nums[i - 1] < nums[i] < nums[i + 1]` holds.

- Otherwise, the beauty is `0`.

You must return the **sum of beauties** of all valid `i`.

---

**🔍 Intuition**

To determine the "beauty" of each element (except the first and last), we need to compare it with both its **immediate neighbors** and also the **max of previous** and **min of next** elements:

- To check if `nums[i]` is greater than all to its left → use a prefix maximum.
- To check if `nums[i]` is less than all to its right → use a suffix minimum.

This allows checking the full condition in O(1) time per element.

---

**🧠 Approach**

1. **Prefix Array**:
   `pref[i]` will store the **maximum** of `nums[0..i]`. This helps in checking if `nums[i] > max of left`.

2. **Suffix Array**:
   `suf[i]` will store the **minimum** of `nums[i..n-1]`. This helps in checking if `nums[i] < min of right`.

3. Iterate over each element from `1` to `n-2`:
   - If `nums[i] > pref[i-1]` and `nums[i] < suf[i+1]`, add 2.
   - Else if `nums[i] > nums[i-1]` and `nums[i] < nums[i+1]`, add 1.

---

**⏱️ Complexity**

- **Time complexity**:
  $$O(n)$$
  - One pass for prefix, one for suffix, and one for scoring.

- **Space complexity**:
  $$O(n)$$
  - Extra space used for `pref` and `suf` arrays.

---

**✅ Code**

_Explanation source: [original post](https://leetcode.com/problems/sum-of-beauty-in-the-array/solutions/6925919/)_

```java
import java.util.*;

public class Solution2012_SumOfBeautyInTheArray_Approach2 {
    public int sumOfBeauties(int[] nums) {
        int n = nums.length;
        int[] pref = new int[n];
        int[] suf = new int[n];

        pref[0] = nums[0];
        for (int i = 1; i < n - 1; i++) {
            pref[i] = Math.max(pref[i - 1], nums[i]);
        }

        suf[n - 1] = nums[n - 1];
        for (int i = n - 2; i > 0; i--) {
            suf[i] = Math.min(suf[i + 1], nums[i]);
        }

        int res = 0;
        for (int i = 1; i < n - 1; i++) {
            if (nums[i] > pref[i - 1] && nums[i] < suf[i + 1]) {
                res += 2;
            } else if (nums[i] > nums[i - 1] && nums[i] < nums[i + 1]) {
                res += 1;
            }
        }
        return res;
    }
}
```

### 💡 Approach 3: Java || Suffix Array Problem || Time complexity : O(n) — [`Solution2012_SumOfBeautyInTheArray_Approach3.java`](./Solution2012_SumOfBeautyInTheArray_Approach3.java)

#### 📝 Explanation

**Complexity**

- Time complexity: O(n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/sum-of-beauty-in-the-array/solutions/6619238/)_

```java
import java.util.*;

public class Solution2012_SumOfBeautyInTheArray_Approach3 {
    public int sumOfBeauties(int[] nums) {
        int sum = 0;
        int n = nums.length;

        int[] minSuffix = new int[n];
        minSuffix[n-1] = nums[n-1];

        for(int i=n-2; i>=0; i--){
            minSuffix[i] = Math.min(minSuffix[i+1], nums[i]);
        }

        int prefix = nums[0];
        for(int i=1; i<n-1; i++){
            if(prefix < nums[i] && nums[i] < minSuffix[i+1]){
                sum += 2;
                prefix = Math.max(prefix, nums[i]);
            }
            else if(nums[i-1] < nums[i] && nums[i] < nums[i+1]){
                sum += 1;
                prefix = Math.max(prefix, nums[i]);
            }
            else{
                prefix = Math.max(prefix, nums[i]);
            }
        }
        return sum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2012_SumOfBeautyInTheArray_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2012_sum_of_beauty_in_the_array/java/Solution2012_SumOfBeautyInTheArray_Approach1Test.java)
- [`Solution2012_SumOfBeautyInTheArray_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2012_sum_of_beauty_in_the_array/java/Solution2012_SumOfBeautyInTheArray_Approach2Test.java)
- [`Solution2012_SumOfBeautyInTheArray_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2012_sum_of_beauty_in_the_array/java/Solution2012_SumOfBeautyInTheArray_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
