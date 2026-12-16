<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #713 — Subarray Product Less Than K

### *Binary Search · Array, Binary Search, Sliding Window, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#713** | 🟡 Medium | Array, Binary Search, Sliding Window, Prefix Sum | [`Solution0713_SubarrayProductLessThanK_Approach1.java`](./Solution0713_SubarrayProductLessThanK_Approach1.java) · [`Solution0713_SubarrayProductLessThanK_Approach2.java`](./Solution0713_SubarrayProductLessThanK_Approach2.java) · [`Solution0713_SubarrayProductLessThanK_Approach3.java`](./Solution0713_SubarrayProductLessThanK_Approach3.java) | [Open Problem](https://leetcode.com/problems/subarray-product-less-than-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `nums` and an integer `k`.

Return the number of contiguous subarrays where the **product** of all the elements in the **subarray** is **strictly less** than `k`.

**Example 1:**
    
    
    **Input:** nums = [10,5,2,6], k = 100
    **Output:** 8
    **Explanation:** The 8 subarrays that have product less than 100 are:
    [10], [5], [2], [6], [10, 5], [5, 2], [2, 6], [5, 2, 6]
    Note that [10, 5, 2] is not included as the product of 100 is not strictly less than k.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3], k = 0
    **Output:** 0
    

**Constraints:**

  * `1 <= nums.length <= 3 * 10^4`
  * `1 <= nums[i] <= 1000`
  * `0 <= k <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0713_SubarrayProductLessThanK_Approach1.java`](./Solution0713_SubarrayProductLessThanK_Approach1.java)

```java
import java.util.*;

public class Solution0713_SubarrayProductLessThanK_Approach1 {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        // Handle edge cases where k is 0 or 1 (no subarrays possible)
        if (k <= 1) return 0;

        int totalCount = 0;
        int product = 1;

        // Use two pointers to maintain a sliding window
        for (int left = 0, right = 0; right < nums.length; right++) {
            // Expand the window by including the element at the right pointer
            product *= nums[right];

            // Shrink the window from the left while the product is greater than or equal to k
            while (product >= k) {
                // Remove the element at the left pointer from the product
                product /= nums[left++];
            }

            // Update the total count by adding the number of valid subarrays with the current window size
            totalCount += right - left + 1;  // right - left + 1 represents the current window size
        }

        return totalCount;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0713_SubarrayProductLessThanK_Approach2.java`](./Solution0713_SubarrayProductLessThanK_Approach2.java)

```java
import java.util.*;

public class Solution0713_SubarrayProductLessThanK_Approach2 {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if (k == 0) return 0;
        double logK = Math.log(k);
        int m = nums.length + 1;
        double[] logsPrefixSum = new double[m];
        
        // Calculate prefix sum of logarithms of elements
        for (int i = 0; i < nums.length; i++) {
            logsPrefixSum[i + 1] = logsPrefixSum[i] + Math.log(nums[i]);
        }

        int totalCount = 0;
        // Calculate subarray count with product less than k
        for (int currIdx = 0; currIdx < m; currIdx++) {
            int low = currIdx + 1, high = m;
            while (low < high) {
                int mid = low + (high - low) / 2;
                if (logsPrefixSum[mid] < logsPrefixSum[currIdx] + logK - 1e-9) {
                    low = mid + 1;
                } else {
                    high = mid;
                }
            }
            totalCount += low - currIdx - 1;
        }
        return totalCount;
    }
}
```

### 💡 Approach 3: Beats 100% Detailed Explnation | Brute Force && Sliding Window | [Cpp/java/Python/Go/javaScript] — [`Solution0713_SubarrayProductLessThanK_Approach3.java`](./Solution0713_SubarrayProductLessThanK_Approach3.java)

#### 📝 Explanation

**Approach 1: Brute Force**

**Intuition**

1. Explore all possible subarrays.
2. Calculate the product of each subarray.
3. If the product is less than `k`, count it as a valid subarray.
4. If the product becomes greater than or equal to `k`, stop extending that subarray since the product will only increase.

**Approach**

1. Start a subarray from every index `i`.
2. Initialize `product = 1`.
3. Extend the subarray one element at a time using index `j`.
4. Multiply `nums[j]` with the current product.
5. If `product < k`, increment the answer.
6. Otherwise, break out of the loop since further extensions will only increase the product.
7. Return the total count of valid subarrays.

**Complexity**

- Time complexity:
  *$$O(n²)$$*

- Space complexity:
  *$$O(1)$$*

**Approach 2: Sliding Window**

**Pattern Matching**

1. The question asks us to count subarrays.
2. Whenever a problem involves exploring all subarrays, Sliding Window is one of the first patterns to consider.
3. The window size is not fixed, so this is a Dynamic Sliding Window problem.
4. We need to maintain a condition: `product < k`.
5. Since all numbers are positive, Sliding Window is a perfect algo.#

**Intuition**

1. We need to count subarrays whose product is less than `k`.
2. Maintain a window whose product is always less than `k`.
3. Expand the window by adding new elements.
4. If the product becomes greater than or equal to `k`, shrink the window from the left until it becomes valid again.
5. Once the window is valid, every subarray ending at `right` and starting anywhere from `left` to `right` is also valid.

**Approach**

1. Initialize two pointers: `left` and `right`.
2. Keep track of the current window product.
3. Expand the window by multiplying `nums[right]`.
4. While the product is greater than or equal to `k`, remove elements from the left side of the window.
5. After making the window valid, count all valid subarrays ending at `right`.
   - Count = `(right - left + 1)`
6. Add this count to the answer.
7. Continue until all elements are processed.

**why count = (right - left + 1) ? why not count++**

**Dry run**

**Edge Case:**

`k <= 0`: The problem definition states that` k` should be strictly positive. If` k` is less than or equal to `0`, no subarray will have a product less than `k`. In the code, we handle this by returning 0 if `k <= 1.`

**Complexity Analysis**

**Time Complexity**: $$O(n)$$
Each element enters and leaves the window at most once.
**Space Complexity**: $$O(1)$$
Only a few variables are used.

**DO UPVOTE AND SHARE IF YOU UNDERSTOOD THE SOLUTION !!❤️**

_Explanation source: [original post](https://leetcode.com/problems/subarray-product-less-than-k/solutions/8346380/)_

```java
import java.util.*;

public class Solution0713_SubarrayProductLessThanK_Approach3 {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int n = nums.length;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            int product = 1;

            for (int j = i; j < n; j++) {
                product *= nums[j];

                if (product < k) {
                    ans++;
                } else {
                    break;
                }
            }
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0713_SubarrayProductLessThanK_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0713_subarray_product_less_than_k/java/Solution0713_SubarrayProductLessThanK_Approach1Test.java)
- [`Solution0713_SubarrayProductLessThanK_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0713_subarray_product_less_than_k/java/Solution0713_SubarrayProductLessThanK_Approach2Test.java)
- [`Solution0713_SubarrayProductLessThanK_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0713_subarray_product_less_than_k/java/Solution0713_SubarrayProductLessThanK_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
